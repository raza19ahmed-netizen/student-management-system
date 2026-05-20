package com.student.management.service;

import com.student.management.dto.StudentDTO;
import com.student.management.dto.StudentExportDTO;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.student.management.repository.StudentFeeRepository;
import com.student.management.entity.Student;
import com.student.management.entity.StudentFee;
import com.student.management.exception.ResourceNotFoundException;
import com.student.management.repository.StudentRepository;
import java.io.File;
import java.io.IOException;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.multipart.MultipartFile;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;
    
    @Autowired
     private StudentFeeRepository feeRepo;

    public Student saveStudent(StudentDTO dto) {
        
        if (repository.existsByEmail(dto.getEmail())) {
        throw new RuntimeException("Email already exists!");
    }

    if (repository.existsByRollNumber(dto.getRollNumber())) {
        throw new RuntimeException("Roll Number already exists!");
    }
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setGender(dto.getGender());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setEmail(dto.getEmail());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setAddress(dto.getAddress());
        student.setCity(dto.getCity());
        student.setState(dto.getState());
        student.setCountry(dto.getCountry());
        student.setRollNumber(dto.getRollNumber());
        student.setDepartment(dto.getDepartment());
        student.setCourse(dto.getCourse());
        student.setSemester(dto.getSemester());
        student.setYear(dto.getYear());
        student.setBatch(dto.getBatch());
        
    Student saved = repository.save(student);

    // 🔥 AUTO CREATE FEE RECORD
    StudentFee fee = new StudentFee();
    fee.setStudentId(saved.getId());
    fee.setTotalFee(50000.0);
    fee.setDiscount(0.0);
    fee.setFinalFee(50000.0);
    fee.setPaidAmount(0.0);
    fee.setPendingAmount(50000.0);

    feeRepo.save(fee);

    return saved;
}
    

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id: " + id));
    }

    public String deleteStudent(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id: " + id));

        repository.delete(student);

        return "Student deleted successfully";
    }
    
    public Student save(Student student){
        return repository.save(student);
    
    }
    public Student updateStudent(Long id, StudentDTO dto) {

        Student existing = repository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id: " + id));
        
    if (!existing.getEmail().equalsIgnoreCase(dto.getEmail()))
            {
                Student emailUser = repository.findByEmail(dto.getEmail());
                if (emailUser != null){
            //&& repository.findByEmail(dto.getEmail())) 
        throw new RuntimeException("Email already exists!");
    }
            }

    if (!existing.getRollNumber().equals(dto.getRollNumber()))
    {
        Student rollUser = repository.findByRollNumber(dto.getRollNumber());
    
               if (rollUser != null){
          //  && repository.findByRollNumber(dto.getRollNumber())) {
        throw new RuntimeException("Roll Number already exists!");
    }
    }
        existing.setFirstName(dto.getFirstName());
existing.setLastName(dto.getLastName());
existing.setGender(dto.getGender());
existing.setDateOfBirth(dto.getDateOfBirth());
existing.setEmail(dto.getEmail());
existing.setPhoneNumber(dto.getPhoneNumber());
existing.setAddress(dto.getAddress());
existing.setCity(dto.getCity());
existing.setState(dto.getState());
existing.setCountry(dto.getCountry());
existing.setRollNumber(dto.getRollNumber());
existing.setDepartment(dto.getDepartment());
existing.setCourse(dto.getCourse());
existing.setSemester(dto.getSemester());
existing.setYear(dto.getYear());
existing.setBatch(dto.getBatch());


        return repository.save(existing);
    }
  
     public Page<Student> getStudentsWithPagination(int page, int size, String sortBy, String sortDir) {

    Sort sort = sortDir.equalsIgnoreCase("asc")
            ? Sort.by(sortBy).ascending()
            : Sort.by(sortBy).descending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repository.findAll(pageable);
}
public StudentExportDTO convertToDTO(Student student) {

    StudentExportDTO dto = new StudentExportDTO();

    dto.setId(student.getId());
    dto.setFirstName(student.getFirstName());
    dto.setLastName(student.getLastName());
    dto.setGender(student.getGender());
    dto.setDateOfBirth(String.valueOf(student.getDateOfBirth()));

    dto.setEmail(student.getEmail());
    dto.setPhoneNumber(student.getPhoneNumber());

    dto.setAddress(student.getAddress());
    dto.setCity(student.getCity());
    dto.setState(student.getState());
    dto.setCountry(student.getCountry());

    dto.setRollNumber(student.getRollNumber());

    dto.setDepartment(student.getDepartment());
    dto.setCourse(student.getCourse());

    dto.setSemester(student.getSemester());
    dto.setYear(student.getYear());
    dto.setBatch(student.getBatch());

    dto.setPhoto(student.getPhoto());

    return dto;
}
public List<StudentExportDTO> getExportData() {

    List<Student> students = repository.findAll();

    return students.stream()
            .map(this::convertToDTO)
            .toList();
}
public Student uploadPhoto(Long id, MultipartFile file) throws IOException {

    Student student = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));

    // 📁 File path
    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
    String uploadDir = "C:/student_photos/";

    File saveFile = new File(uploadDir + fileName);
    file.transferTo(saveFile);

    // DB में path save
    student.setPhoto("student_photos/" + fileName);

    return repository.save(student);
}
}
