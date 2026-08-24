/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitaladminstration;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author thand
 */
public class HospitalAdminstration {
    
    private static ArrayList<Patients>patients=new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args){
        BedManagement.initializeBeds();
        int choice = 0;
        //menu loop(feature 1)
        while(choice!=8){
        System.out.println("---Hospital patient management system---");
        System.out.println("1. Register Patient");
        System.out.println("2. View all Patients");
        System.out.println("3.Search Patient by ID");
        System.out.println("4. Update Patient Details");
        System.out.println("5. Delete Patient");
        System.out.println("6.Bed Management");
        System.out.println("7 .Reports");
        System.out.println("8.Exit");
        System.out.print("Enter choice: ");
        choice=scanner.nextInt();
        scanner.nextLine();
        //choices
        if(choice==1){
            registerPatient();
        }else if(choice==2){
            viewPatient();
        }else if(choice==3){
            searchPatient();
        }else if(choice==4){
            updatePatient();
        }else if(choice==5){
            deletePatient();
         }else if(choice==6){
        BedManagement.bedMenu(patients);
        }else if(choice==7){
        Reports.ReportMenu(patients, BedManagement.getBeds());
        }else if(choice==8){
            System.out.println("Goodbye");
        }else{
            System.out.println("Invalid option.Please try again");
        }
    }
    }
    public static void registerPatient(){
        String id;
        while(true){
        System.out.println("Enter Patient ID : ");
         id =scanner.nextLine();
         if(id.matches("\\d{13}")){
             break;
         }
         System.out.println("Error: Ensure patient id contain 13 digits.Try again");
        }
       
        //validate,check for duplicates
        for(Patients i : patients){
          if(i.getPatientID().equals(id)){
              System.out.println("Error: Patient ID already exists");
              return;
          }
        }
        System.out.print("Enter First Name : ");
        String first = scanner.nextLine();
        System.out.print("Enter Last Name : ");
        String last = scanner.nextLine();
        
        //validate age
        int age=-1;
        while(age<=0){
            System.out.print("Enter Age(Positive number) : ");
            if(scanner.hasNextInt()){
                age=scanner.nextInt();
                scanner.nextLine();
                if(age<=0){
                    System.out.println("Age must be a positive number.");
                }
            }else{
                System.out.println("Invalid. Please input a number");
                scanner.nextLine();
            }
        }
        //validate gender
        String gender="";
        while(true){
        System.out.print("Enter Gender (Male/Female/Other): ");
        gender=scanner.nextLine();
        if(gender.equalsIgnoreCase("Male")||
           gender.equalsIgnoreCase("Female")||
           gender.equalsIgnoreCase("Other")){
            break;
        }else{
            System.out.println("Invalid gender.Please try again.");
        }
        }
        System.out.print("Enter Medical Condition: ");
        String condition=scanner.nextLine();
        
        //validate category input
        PatientCategory category= null;
        while(true){
            System.out.print("Enter category(Inpatient/Outpatient/Emergency): ");
            String catInput=scanner.nextLine();
            if(catInput.equalsIgnoreCase("Inpatient")){
                category=PatientCategory.INPATIENT;
                break;
            }else if( catInput.equalsIgnoreCase("Outpatient")){
                category=PatientCategory.OUTPATIENT;
                break;
            }else if(catInput.equalsIgnoreCase("Emergency")){
                category=PatientCategory.EMERGENCY;
            break;
        }else{
            System.out.println("Invalid category. Please choose Inpatient,Outpatient or Emergency");
                }
        }
        //made the change
        Patients i;
        if(category==PatientCategory.INPATIENT){
         i= new Inpatient(id,first,last,age,gender,condition,category, "not Assigned", "not Assigned");
        }else{
            i=new Patients(id, first, last, age, gender, condition, category);
        }
    
            patients.add(i);
        
        System.out.println("Patient registered successfully!");
    }
    public static void viewPatient(){
        if(patients.isEmpty()){
            System.out.println("No patients registered yet");
        }else{
            System.out.println("---Patient List---");
            System.out.printf("|%-15s|%-15s|%-15s|%-5s|%-20s|%-12s|%n",
                     "patientID","firstName","lastName","age","MedicalCondition","category");
            for(Patients i : patients){
                i.displayDetails();
            }
            System.out.println("---------------------");
        }
    }
    public static void sortPatientBySurname(){
        patients.sort((p1,p2)-> 
        p1.getLastName().compareToIgnoreCase(p2.getLastName())
                );
        System.out.println("Patients sorted by Surname.");
    }
    public static void searchPatient(){
        System.out.print("Enter Patient ID to search: ");
        String id=scanner.nextLine();
       
        for(Patients i : patients){
            if(i.getPatientID().equals(id)){
                System.out.println("Patient found: ");
                i.displayDetails();
                return;
            }
        }
        System.out.println("Patient not found.");
    }
    public static void updatePatient(){
        System.out.print("Enter Patient ID to update: ");
        String id=scanner.nextLine();
        for(Patients i: patients){
        if(i.getPatientID().equals(id)){
            System.out.println("Updating details for patient: "+ id);
            System.out.println("Enter new First name: ");
            i.setFirstName(scanner.nextLine());
            System.out.print("Enter new Last name: ");
            i.setLastName(scanner.nextLine());
            
            //validate age again
            int age=-1;
        while(age<=0){
            System.out.print("Enter Age(Positive number) : ");
            if(scanner.hasNextInt()){
                age=scanner.nextInt();
                scanner.nextLine();
                if(age<=0){
                    System.out.println("Age must be a positive number.");
                }
            }else{
                System.out.println("Invalid. Please input a number");
                scanner.nextLine();
            }
        }
        i.setAge(age);
        
        String gender;
        while(true){
        System.out.print("Enter Gender (Male/Female/Other): ");
        gender=scanner.nextLine();
        if(gender.equalsIgnoreCase("Male")||
           gender.equalsIgnoreCase("Female")||
           gender.equalsIgnoreCase("Other")){
            break;
        }else{
            System.out.println("Invalid gender.Please try again.");
        }
        }
        i.setGender(gender);
        
        System.out.print("Enter new Medical Condition:");
        i.setMedicalCondition(scanner.nextLine());
        //validate category again
       PatientCategory category= null;
        while(true){
            System.out.print("Enter category(Inpatient/Outpatient/Emergency): ");
            String catInput=scanner.nextLine();
            if(catInput.equalsIgnoreCase("Inpatient")){
                category=PatientCategory.INPATIENT;
                break;
            }else if( catInput.equalsIgnoreCase("Outpatient")){
                category=PatientCategory.OUTPATIENT;
                break;
            }else if(catInput.equalsIgnoreCase("Emergency")){
                category=PatientCategory.EMERGENCY;
            break;
        }else{
            System.out.println("Invalid category. Please choose Inpatient,Outpatient or Emergency");
                }
        }
         i.setCategory(category);
        System.out.println("Patient updated successfully");
        return;
        }
    }
System.out.println("Patient not found");
    }
    public static void deletePatient(){
        System.out.print("Enter Patient ID to delete: ");
        String id= scanner.nextLine();
        
        for(Patients i: patients){
            if(i.getPatientID().equals(id)){
                System.out.print("Are you sure you want to delete this patient? (Y/N)");
                String confirm=scanner.nextLine();
                if(confirm.equalsIgnoreCase("Y")){
                    patients.remove(i);
                    System.out.println("Patient deleted successfully!");
                    
                }else{
                    System.out.println("Delete cancelled.");
                }
                return;
            }
        }
        System.out.println("Patient not found.");
    }
    
    }
