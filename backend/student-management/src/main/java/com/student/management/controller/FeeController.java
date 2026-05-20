
package com.student.management.controller;


import com.itextpdf.kernel.geom.PageSize;
import com.student.management.dto.PaymentDTO;
import com.student.management.entity.StudentFee;
import com.student.management.repository.StudentFeeRepository;
import com.student.management.service.FeeService;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.student.management.entity.Student;
import com.student.management.repository.StudentRepository;

import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fee")
public class FeeController {

    @Autowired
    private FeeService service;

    @Autowired
    private StudentFeeRepository feeRepo;
    
    @Autowired
    private StudentRepository studentRepo;

    // ✅ PAY
    @PostMapping("/pay")
    public String pay(@RequestBody PaymentDTO dto) {
        service.payFee(dto);
        return "Payment Done";
    }

    // ✅ GET FEE
    @GetMapping("/{id}")
    public StudentFee getFee(@PathVariable Long id) {
        return service.getStudentFee(id);
    }

    // ✅ PENDING LIST (JSON)
    @GetMapping("/report/pending")
    public List<StudentFee> getPendingFees() {
        return feeRepo.findAll().stream()
                .filter(f -> f.getPendingAmount() > 0)
                .toList();
    }

    // ✅ PDF DOWNLOAD
    @GetMapping("/report/pending/pdf")
public void downloadPdf(HttpServletResponse response) throws Exception {

    List<StudentFee> list = feeRepo.findAll();

    response.setContentType("application/pdf");

    response.setHeader(
        "Content-Disposition",
        "attachment; filename=Student_Fee_Status_Report.pdf"
    );

    Document doc = new Document();

    PdfWriter.getInstance(
        doc,
        response.getOutputStream()
    );

    doc.open();

    // TITLE
    Font titleFont = FontFactory.getFont(
        FontFactory.HELVETICA_BOLD,
        22
    );

    Paragraph title = new Paragraph(
        "STUDENT FEE STATUS REPORT",
        titleFont
    );

    title.setAlignment(Element.ALIGN_CENTER);

    doc.add(title);

    doc.add(new Paragraph(
        "Generated On: "
        + java.time.LocalDate.now()
    ));

    doc.add(new Paragraph(" "));

    // TABLE
    PdfPTable table = new PdfPTable(10);

    table.setWidthPercentage(100);

    table.addCell("ID");
    table.addCell("Student Name");
    table.addCell("Roll No");
    table.addCell("Department");
    table.addCell("Course");
    table.addCell("Phone");
    table.addCell("Total Fee");
    table.addCell("Paid");
    table.addCell("Pending");
    table.addCell("Status");

    double totalPaid = 0;
    double totalPending = 0;

    for (StudentFee f : list) {

        Student s =
            studentRepo.findById(f.getStudentId())
            .orElse(null);

        if (s == null) continue;

        table.addCell(
            String.valueOf(s.getId())
        );

        table.addCell(
            s.getFirstName()
            + " "
            + s.getLastName()
        );

        table.addCell(
            s.getRollNumber()
        );

        table.addCell(
            s.getDepartment()
        );

        table.addCell(
            s.getCourse()
        );

        table.addCell(
            s.getPhoneNumber()
        );

        table.addCell(
            "₹" + f.getTotalFee()
        );

        table.addCell(
            "₹" + f.getPaidAmount()
        );

        table.addCell(
            "₹" + f.getPendingAmount()
        );

        String status =
            f.getPendingAmount() > 0
            ? "PENDING"
            : "PAID";

        table.addCell(status);

        totalPaid += f.getPaidAmount();

        totalPending += f.getPendingAmount();
    }

    doc.add(table);

    doc.add(new Paragraph(" "));

    // SUMMARY
    doc.add(new Paragraph(
        "Total Paid Amount: ₹"
        + totalPaid
    ));

    doc.add(new Paragraph(
        "Total Pending Amount: ₹"
        + totalPending
    ));

    doc.add(new Paragraph(" "));

    // FOOTER
    Paragraph footer = new Paragraph(
        "Authorized Signature"
    );

    footer.setAlignment(Element.ALIGN_RIGHT);

    doc.add(footer);

    doc.close();
}
    @GetMapping("/pdf/{id}")
public void generateStudentPdf(@PathVariable Long id,
                              HttpServletResponse response) throws Exception {

    StudentFee f = feeRepo.findByStudentId(id);

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=receipt.pdf");

    Document doc = new Document();
    PdfWriter.getInstance(doc, response.getOutputStream());

    doc.open();

    doc.add(new Paragraph("ABC Institute"));
    doc.add(new Paragraph("Fee Receipt\n\n"));

    doc.add(new Paragraph("Student ID: " + f.getStudentId()));
    doc.add(new Paragraph("Total Fee: ₹" + f.getTotalFee()));
    doc.add(new Paragraph("Paid: ₹" + f.getPaidAmount()));
    doc.add(new Paragraph("Pending: ₹" + f.getPendingAmount()));

    doc.close();
}
}