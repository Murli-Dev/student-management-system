package com.student.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.aspectj.bridge.Message;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message =  "Name is required")
    @Size(min = 3, max = 50, message = "Name must be betwwen 3 and 50 characters")
    private String name;

    @NotBlank(message =  "Email is required")
    @Email(message =  "Enter a valid email")
    private String email;

    @NotBlank(message = "Course is required")
    private String course;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}",message = "phone number mut bhi exactly 10 digits")
    private String phone;

    @NotBlank(message = "Address id required")
    private String address;

    public Student(){

    }

   public Student(Long id, String name, String email, String course, String phone, String address ){
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.phone = phone;
        this.address = address;
   }

   public Long getID(){
        return id;
   }
   public void setID(Long id){
        this.id =id;
   }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
