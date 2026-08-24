/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitaladminstration;

/**
 *
 * @author thand
 */
public class Patients {
    private String patientID;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;
    
    //constructors
    public Patients(String patientID , String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory category){
        this.patientID= patientID;
        this.firstName= firstName;
        this.lastName= lastName;
        this.age= age;
        this.gender= gender;
        this.medicalCondition= medicalCondition;
        this.category= category;    
    }
    //getters
    public String getPatientID(){return patientID;}
    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName;}
    public int getAge(){return age;}
    public String getGender(){return gender;}
    public String getMedicalCondition(){return medicalCondition;}
    public PatientCategory getCategory(){return category;}
    
    //setters
    public void setPatientID(String patientID){this.patientID = patientID; }
    public void setFirstName(String firstName){this.firstName= firstName; }
    public void setLastName(String lastName){this.lastName= lastName; }
    public void setAge(int age){this.age= age; }
    public void setGender(String gender){this.gender= gender; }
    public void setMedicalCondition(String medicalCondition){this.medicalCondition= medicalCondition; }
    public void setCategory(PatientCategory category){this.category= category; }
    
    //display
    public void displayDetails(){
        System.out.printf("|%-15s|%-15s|%-15s|%-5s|%-20s|%-12s|%n",
                 patientID,
                firstName,
                lastName,
                age,
                medicalCondition,
                 category);
    }
}
