package com.student.management.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

public class StudentDTO {

 private Long id;
   @NotBlank(message = "First Name is required")
private String firstName;
   @NotBlank(message = "Last Name is required")
private String lastName;
private String gender;
@Past(message = "Date of Birth must be in the past")
private LocalDate dateOfBirth;
   @NotBlank(message = "Email is required")
   @Email(message = "Invalid Email Format")
private String email;
   @NotBlank(message = "Phone Number is required")
   @Pattern(regexp = "^[0-9]{10}$", message = "Phone Number must be 10 digits")
private String phoneNumber;
private String address;
  @NotBlank(message = "City is required")
private String city;
private String state;
private String country;
@NotBlank(message = "Course is required")
private String rollNumber;
@NotBlank(message = "Roll Number is required")
private String department;
@NotBlank(message = "Course is required")
private String course;
@Min(value = 1, message = "Semester must be at least 1")
@Max(value = 8, message = "Semester cannot be more than 8")
private Integer semester;
@Min(value = 1, message = "Year must be at least 1")
@Max(value = 4, message = "Year cannot be more than 4")
private Integer year;
@NotNull(message = "Batch is required")
private Integer batch;

    public StudentDTO() {
    }

  public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth){
        this.dateOfBirth = dateOfBirth;
    }
   
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    
    public String getAddress() {
       return address;
    }
    
    public void setAddress(String address){
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    public void setCity(String city){
        this.city = city;
    }
    public String getState() {
    return state;
    }
    public void setState(String state){
        this.state = state;
    }
    
    public String getCountry() {
       return country;
    }
    public void setCountry(String country){
        this.country = country;
    }
    public String getCourse() {
        return course;
    }
    
    public String getRollNumber() {
    return rollNumber;
    }
    public void setRollNumber(String rollNumber){
        this.rollNumber = rollNumber;
    }
    
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    
    public Integer getSemester() {
    return semester;
    }
    public void setSemester(Integer semester){
        this.semester = semester;
    }
    
    public Integer getYear() {
    return year;
    }
    public void setYear(Integer year){
        this.year = year;
    }
   
    public void setCourse(String course) {
        this.course = course;
    }
     public Integer getBatch(){
        return batch;
    }
    
    public void setBatch(Integer batch){
        this.batch = batch;
    }
    
    
}