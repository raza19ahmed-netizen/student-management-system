
package com.student.management.dto;
public class StudentExportDTO {

    private Long id;

    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;

    private String email;
    private String phoneNumber;

    private String address;
    private String city;
    private String state;
    private String country;

    private String rollNumber;

    private String department;
    private String course;

    private Integer semester;
    private Integer year;
    private Integer batch;

    private String photo; // ⭐ image file name

    // ✅ Default Constructor
    public StudentExportDTO() {
    }

    // ✅ All Args Constructor
    public StudentExportDTO(Long id, String firstName, String lastName, String gender, String dateOfBirth,
                            String email, String phoneNumber, String address, String city,
                            String state, String country, String rollNumber,
                            String department, String course, Integer semester,
                            Integer year,Integer batch, String photo) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.city = city;
        this.state = state;
        this.country = country;
        this.rollNumber = rollNumber;
        this.department = department;
        this.course = course;
        this.semester = semester;
        this.year = year;
        this.batch = batch;
        this.photo = photo;
    }

    // ✅ GETTERS & SETTERS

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

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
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

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
    public Integer getBatch(){
        return batch;
    }
    
    public void setBatch(Integer batch){
        this.batch = batch;
    }
    
    
}
