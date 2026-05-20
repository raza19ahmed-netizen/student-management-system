
package com.student.management.controller;

import com.student.management.dto.AttendanceDTO;
import com.student.management.dto.AttendanceResponseDTO;
import com.student.management.entity.Attendance;
import com.student.management.service.AttendanceService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.student.management.entity.Student;
import com.student.management.repository.AttendanceRepository;
import com.student.management.repository.StudentRepository;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService service;
    
    @Autowired
private StudentRepository studentRepo;
    
  @Autowired
private AttendanceRepository repo;
  
    @PostMapping("/mark")
    public String mark(@RequestBody AttendanceDTO dto) {
        service.markAttendance(dto);
        return "Attendance Saved";
    }

    @GetMapping("/monthly/{id}")
    public List<Attendance> get(@PathVariable Long id,
                               @RequestParam int month,
                               @RequestParam int year) {
        return service.getMonthly(id, month, year);
    }
    @GetMapping("/report/{id}")
public AttendanceResponseDTO report(
        @PathVariable Long id,
        @RequestParam int month,
        @RequestParam int year) {

    return service.getMonthlyReport(id, month, year);
}
@PostMapping("/bulk")
public void bulk(@RequestBody List<AttendanceDTO> list) {

    for (AttendanceDTO dto : list) {
        service.markAttendance(dto);
    }
}
@GetMapping("/{id}")
public List<Attendance> getAttendance(
        @PathVariable Long id,
        @RequestParam int month,
        @RequestParam int year) {

    return service.getMonthly(id, month, year);
}

@GetMapping("/dashboard")
public Map<String, Double> getDashboardAttendance() {

    List<Attendance> list = repo.findAll();

    int total = list.size();

    int present = 0;

    for (Attendance a : list) {

        if (a.getStatus().equals("PRESENT")) {
            present++;
        }
    }

    double percentage = 0;

    if (total > 0) {

        percentage =
            (present * 100.0) / total;
    }

    Map<String, Double> map = new HashMap<>();

    map.put("percentage", percentage);

    return map;
}

@GetMapping("/report/pdf/{id}")
public void downloadAttendancePdf(
        @PathVariable Long id,
        @RequestParam int month,

        @RequestParam int year,
        HttpServletResponse response) throws Exception {
    
    Student student =
    studentRepo.findById(id).orElseThrow();

    List<Attendance> list =
            service.getMonthly(id, month, year);
   int p = 0;
   int a = 0;
   int h = 0;

for (Attendance at : list) {

    if (at.getStatus().equals("PRESENT"))
        p++;

    else if (at.getStatus().equals("ABSENT"))
        a++;

    else
        h++;
}
    double percentage = 0;

if ((p + a) > 0) {

    percentage =
        (p * 100.0) / (p + a);
}



    response.setContentType("application/pdf");

    response.setHeader(
            "Content-Disposition",
            "attachment; filename=attendance.pdf");

    Document doc = new Document();

    PdfWriter.getInstance(
            doc,
            response.getOutputStream());

    doc.open();
    
  
    
    doc.add(new Paragraph(
    "ABC Institute"));

doc.add(new Paragraph(
    "Monthly Attendance Report"));

doc.add(new Paragraph(" "));

doc.add(new Paragraph(
    "Student Name: "
    + student.getFirstName()
    + " "
    + student.getLastName()));

doc.add(new Paragraph(
    "Course: "
    + student.getCourse()));

doc.add(new Paragraph(
    "Roll Number: "
    + student.getRollNumber()));

doc.add(new Paragraph(" "));

   doc.add(new Paragraph(
    "Attendance Percentage: "
    + String.format("%.2f", percentage)
    + "%"));
    doc.add(new Paragraph(" "));
    
    PdfPTable table = new PdfPTable(2);

table.addCell("Date");
table.addCell("Status");

for (Attendance at : list) {

    table.addCell(
        at.getDate().toString());

    table.addCell(
        at.getStatus());
}

    for (Attendance at : list) {

        if (at.getStatus().equals("PRESENT")) p++;
        else if (at.getStatus().equals("ABSENT")) a++;
        else h++;
        
        doc.add(table);

doc.close();

        doc.add(new Paragraph(
                at.getDate() +
                " : " +
                at.getStatus()));
    }

    doc.add(new Paragraph(" "));
    doc.add(new Paragraph("Present: " + p));
    doc.add(new Paragraph("Absent: " + a));
    doc.add(new Paragraph("Holiday: " + h));

    double per = (p * 100.0) / (p + a);

    doc.add(new Paragraph(
            "Attendance %: " + per));

    doc.close();
}

}