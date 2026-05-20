package com.student.management.controller;

import com.student.management.dto.StudentDTO;
import com.student.management.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.student.management.response.ApiResponse;
import com.student.management.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import io.swagger.v3.oas.annotations.Operation;
import java.io.File;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;
import com.student.management.dto.StudentExportDTO;
import com.student.management.entity.Student;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Image;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import java.io.PrintWriter;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;

import com.itextpdf.layout.element.Cell;

import com.itextpdf.layout.properties.HorizontalAlignment;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.itextpdf.barcodes.BarcodeQRCode;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;



@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;
    
    @Autowired
    private StudentRepository repository;
    
    @Autowired
private StudentRepository repo;
    
    @Operation(summary = "Add new student")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // http standart code improve//
    public ApiResponse<Student> addStudent(@Valid @RequestBody StudentDTO dto) {
    Student student = service.saveStudent(dto);
    return new ApiResponse<>("success", "Student created successfully", student);
}
    @Operation(summary = "Get all students with pagination + sorting")
@GetMapping
public ApiResponse<Page<Student>> getStudents(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String sortDir) {

    Page<Student> data = service.getStudentsWithPagination(page, size, sortBy, sortDir);

    return new ApiResponse<>("success", "Students fetched successfully", data);
}
 
    @Operation(summary = "Get student by ID")
    @GetMapping("/{id}")
    public ApiResponse<Student> getStudent(@PathVariable Long id) {
        Student student = service.getStudentById(id);
        return new ApiResponse<>("success", "Student fetched successfully", student);
    }

    @Operation(summary = "Delete student")
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteStudent(@PathVariable Long id) {
     service.deleteStudent(id);
     return new ApiResponse<>("success", "Student deleted successfully", null);

    }
    
    @Operation(summary = "Update student")
    @PutMapping("/{id}")
    public ApiResponse<Student> updateStudent(@PathVariable Long id,@Valid @RequestBody StudentDTO dto) {
    Student updated = service.updateStudent(id, dto);
     return new ApiResponse<>("success", "Student updated successfully", updated);
}
    @Operation(summary = "Check duplicate email")
    @GetMapping("/check-email")
    public Map<String, Boolean> checkEmail(@RequestParam String email,
     @RequestParam(required = false)Long id)    
      {
          Student s = repository.findByEmail(email);
    boolean exists = (s != null && !s.getId().equals(id));
    return Map.of("exists", exists);
      }
     
   @Operation(summary = "Check duplicate roll number")
   @GetMapping("/check-roll")
   public Map<String, Boolean> checkRoll(@RequestParam String roll,
   @RequestParam(required = false)Long id)   
   {
       Student s = repository.findByRollNumber(roll);
       boolean exists = (s != null && !s.getId().equals(id));
       return Map.of("exists", exists);
    }
   
  
  @PostMapping("/{id}/upload-photo")
public ApiResponse<String> uploadPhoto(@PathVariable Long id,
                                       @RequestParam("file") MultipartFile file) {

    try {
        System.out.println("Upload API called 🔥");

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        String path = "C:/student_photos/" + fileName;
        file.transferTo(new File(path));

        Student student = service.getStudentById(id);

        student.setPhoto(fileName);
        repo.save(student);   // 🔥 MUST

        System.out.println("Saved in DB: " + fileName);

        return new ApiResponse<>("success", "Photo uploaded", fileName);

    } catch (Exception e) {
        e.printStackTrace();
        throw new RuntimeException("Upload failed");
    }
}
@GetMapping("/export/pdf")
public void exportPDF(HttpServletResponse response) throws Exception {

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=students.pdf");

    List<StudentExportDTO> list = service.getExportData();

    PdfWriter writer = new PdfWriter(response.getOutputStream());
    PdfDocument pdf = new PdfDocument(writer);
    Document document = new Document(pdf,PageSize.A4.rotate());

    document.add(new Paragraph("STUDENT REPORT").setBold().setFontSize(18));
    
    float[] columnWidths = {50,80,80,60,80,10,100,100,80,80,80,80,60,60,60,100,100,100};
    Table table = new Table(columnWidths);
    table.setWidth(UnitValue.createPercentValue(100));
    table.setFontSize(8);
    table.setTextAlignment(TextAlignment.CENTER);
    
    String[] headers = {
        "ID","FirstName","LasstName", "Gender","DOB","Email","Phone","Address",
        "City","State","Country","Roll","Dept","Course","Sem","Year","Batch","Photo"
    };

    for (String h : headers) {
        table.addCell(h);
    }

    for (StudentExportDTO s : list) {

        table.addCell(String.valueOf(s.getId()));
        table.addCell(s.getFirstName());
        table.addCell(s.getLastName());
        table.addCell(s.getGender());
        table.addCell(s.getDateOfBirth());
        table.addCell(s.getEmail());
        table.addCell(s.getPhoneNumber());
        table.addCell(s.getAddress());
        table.addCell(s.getCity());
        table.addCell(s.getState());
        table.addCell(s.getCountry());
        table.addCell(s.getRollNumber());
        table.addCell(s.getDepartment());
        table.addCell(s.getCourse());
        table.addCell(String.valueOf(s.getSemester()));
        table.addCell(new Paragraph(String.valueOf(s.getYear())));
        table.addCell(String.valueOf(s.getBatch()));

        // PHOTO
        try {
        Image img = new Image(
            ImageDataFactory.create("C:/student_photos/" + s.getPhoto())
        );
        img.setWidth(50);
        img.setHeight(50);
        Cell cell = new Cell();
        cell.add(img);
        table.addCell(cell);
    } catch (Exception e) {
        table.addCell("No Image"); // fallback
    }
    }

    document.add(table);
    document.close();
}
@GetMapping("/export/excel")
public void exportExcel(HttpServletResponse response) throws Exception {

    response.setContentType("application/octet-stream");
    response.setHeader("Content-Disposition", "attachment; filename=students.xlsx");

    List<StudentExportDTO> list = service.getExportData();

    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("Students");

    String[] columns = {
        "ID","Name","Gender","DOB","Email","Phone","Address",
        "City","State","Country","Roll","Dept","Course","Sem","Year","Batch","Photo"
    };

    Row header = sheet.createRow(0);

    for (int i = 0; i < columns.length; i++) {
        header.createCell(i).setCellValue(columns[i]);
    }

    int rowNum = 1;

    for (StudentExportDTO s : list) {
        Row row = sheet.createRow(rowNum++);

        row.createCell(0).setCellValue(s.getId());
        row.createCell(1).setCellValue(s.getFirstName());
        row.createCell(2).setCellValue(s.getLastName());
        row.createCell(3).setCellValue(s.getGender());
        row.createCell(4).setCellValue(s.getDateOfBirth());
        row.createCell(5).setCellValue(s.getEmail());
        row.createCell(6).setCellValue(s.getPhoneNumber());
        row.createCell(7).setCellValue(s.getAddress());
        row.createCell(8).setCellValue(s.getCity());
        row.createCell(9).setCellValue(s.getState());
        row.createCell(10).setCellValue(s.getCountry());
        row.createCell(11).setCellValue(s.getRollNumber());
        row.createCell(12).setCellValue(s.getDepartment());
        row.createCell(13).setCellValue(s.getCourse());
        row.createCell(14).setCellValue(s.getSemester());
        row.createCell(15).setCellValue(s.getYear());
        row.createCell(16).setCellValue(s.getBatch());
        row.createCell(17).setCellValue(s.getPhoto());
    }

    for (int i = 0; i < columns.length; i++) {
        sheet.autoSizeColumn(i);
    }

    workbook.write(response.getOutputStream());
    workbook.close();
}
@GetMapping("/export/csv")
public void exportCSV(HttpServletResponse response) throws Exception {

    response.setContentType("text/csv");
    response.setHeader("Content-Disposition", "attachment; filename=students.csv");

    List<Student> list = service.getAllStudents();

    PrintWriter writer = response.getWriter();

    writer.println("ID,First Name,Last Name,Gender,DOB,Email,Phone,Address,City,State,Country,Roll,Department,Course,Semester,Year,Batch,Photo");

    for (Student s : list) {
        writer.println(
                s.getId() + "," +
                s.getFirstName() + "," +
                s.getLastName() + "," +
                s.getGender() + "," +
                s.getDateOfBirth() + "," +
                s.getEmail() + "," +
                s.getPhoneNumber() + "," +
                s.getAddress() + "," +
                s.getCity() + "," +
                s.getState() + "," +
                s.getCountry() + "," +
                s.getRollNumber() + "," +
                s.getDepartment() + "," +
                s.getCourse() + "," +
                s.getSemester() + "," +
                s.getYear() + "," +
                s.getBatch() + "," +
                s.getPhoto()
        );
    }

    writer.flush();
    writer.close();
}
@GetMapping("/export/pdf/{id}")
public void fullPDF(@PathVariable Long id, HttpServletResponse response) throws Exception {

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=student_full.pdf");

    Student s = service.getStudentById(id);

    PdfDocument pdf = new PdfDocument(new PdfWriter(response.getOutputStream()));
    Document doc = new Document(pdf, PageSize.A4);

    doc.add(new Paragraph("Student Details").setBold().setFontSize(16));

    doc.add(new Paragraph("Name: " + s.getFirstName() + " " + s.getLastName()));
    doc.add(new Paragraph("Email: " + s.getEmail()));
    doc.add(new Paragraph("Phone: " + s.getPhoneNumber()));
    doc.add(new Paragraph("Department: " + s.getDepartment()));
    doc.add(new Paragraph("Course: " + s.getCourse()));
    doc.add(new Paragraph("Semester: " + s.getSemester()));
    doc.add(new Paragraph("Year: " + s.getYear()));
    doc.add(new Paragraph("Batch: " + s.getBatch()));
    // photo
    try {
        Image img = new Image(ImageDataFactory.create("C:/student_photos/" + s.getPhoto()));
        img.setWidth(120);
        doc.add(img);
    } catch (Exception e) {
        doc.add(new Paragraph("No Image"));
    }

    doc.close();
}
@GetMapping("/export/idcard/{id}")
public void exportIDCard(@PathVariable Long id, HttpServletResponse response) throws Exception {

    Student s = service.getStudentById(id);

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "inline; filename=idcard.pdf");

    PdfWriter writer = new PdfWriter(response.getOutputStream());
    PdfDocument pdf = new PdfDocument(writer);
    

Document doc = new Document(pdf, new PageSize(260,420));
doc.setMargins(15, 15, 15, 15);
    // 🔥 MAIN CARD BOX
    Table card = new Table(1);
    card.setWidth(UnitValue.createPercentValue(100));

    Cell container = new Cell();
    container.setBorder(new SolidBorder(ColorConstants.BLUE, 2));
    container.setPadding(10);
    container.setBackgroundColor(new DeviceRgb(216, 243, 220)); // light green

    // 🔥 HEADER
    Paragraph header = new Paragraph("ABC COLLEGE")
        .setBold()
        .setFontSize(14)
        .setFontColor(ColorConstants.BLACK)
        .setTextAlignment(TextAlignment.CENTER)
        .setBackgroundColor(new DeviceRgb(183, 228, 199)) // light green
        .setPadding(5);

    container.add(header);

    container.add(new Paragraph("\n"));

    // 🔥 PHOTO
    if (s.getPhoto() != null) {
        String path = "C:/student_photos/" + s.getPhoto();

        Image img = new Image(ImageDataFactory.create(path));
        img.setWidth(90);
        img.setHeight(90);
        img.setHorizontalAlignment(HorizontalAlignment.CENTER);

        container.add(img);
    }

    container.add(new Paragraph("\n"));

    // 🔥 NAME
    container.add(new Paragraph(s.getFirstName() + " " + s.getLastName())
            .setBold()
            .setFontSize(12)
            .setTextAlignment(TextAlignment.CENTER));

    // 🔥 COURSE
    container.add(new Paragraph(s.getCourse() + " - " + s.getDepartment())
            .setFontSize(10)
            .setTextAlignment(TextAlignment.CENTER));

    // 🔥 ROLL
    container.add(new Paragraph("Roll No: " + s.getRollNumber())
            .setFontSize(10)
            .setTextAlignment(TextAlignment.CENTER));

    // 🔥 YEAR
    container.add(new Paragraph("Year: " + s.getYear())
            .setFontSize(10)
            .setTextAlignment(TextAlignment.CENTER));
    
    // 🔥 BATCH
    container.add(new Paragraph("Batch: " + s.getBatch())
            .setFontSize(10)
            .setTextAlignment(TextAlignment.CENTER));

    container.add(new Paragraph("\n"));

    // 🔥 QR CODE
    String qrData = "ID: " + s.getId() +
                "\nName: " + s.getFirstName() +
                "\nCourse: " + s.getCourse() + 
                "\nBatch: " + s.getBatch();

    BarcodeQRCode qr = new BarcodeQRCode(qrData);
    Image qrImage = new Image(qr.createFormXObject(pdf));
    qrImage.setWidth(80);
    qrImage.setHeight(80);
    qrImage.setHorizontalAlignment(HorizontalAlignment.CENTER);

    container.add(qrImage);

    container.add(new Paragraph("\n"));

    // 🔥 FOOTER
    container.add(new Paragraph("Valid Till: 2028")
            .setFontSize(9)
            .setTextAlignment(TextAlignment.CENTER));

    card.addCell(container);
    doc.add(card);

    doc.close();
}
}