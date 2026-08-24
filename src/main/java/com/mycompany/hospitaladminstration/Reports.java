/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitaladminstration;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author thand
 */
public class Reports {
    private static Scanner scanner = new Scanner (System.in);
    //The main report menu
    public static void ReportMenu(ArrayList<Patients> patients,String[][]beds) {
        int choice=0;
        while(choice!=7){
            System.out.println("--Reports Menu---");
            System.out.println("1.All Registered Patients");
            System.out.println("2.All Available beds");
            System.out.println("3.All Occupied Beds");
            System.out.println("4.Total Registered patients");
            System.out.println("5.Total Occupied Beds");
            System.out.println("6.Ward Occupancy Beds");
            System.out.println("7.Back to main menu");
            System.out.println("Enter choice: ");
            choice=scanner.nextInt();
            scanner.nextLine();
            
            if(choice==1){
                reportAllPatients(patients);
            }else if(choice==2){
                reportAvaiableBeds(beds);
            }else if(choice==3){
                reportOccupiedBeds(beds);
            }else if(choice==4){
                reportTotalPatients(patients);
            }else if(choice==5){
                reportTotalOccupiedBeds(beds);
            }else if(choice==6){
                reportOccupancyPercentage(beds);
            }
        }
    }
    //choice 1: all registered patients
    public static void reportAllPatients(ArrayList<Patients> patients){
        if(patients.isEmpty()){
            System.out.println("No patients registered");
        }else{
            System.out.println("---Patient Report---");
            System.out.printf("|%-15s|%-15s|%-15s|%-5s|%-20s|%-12s|%n", "PatientID","FirstName","LastName","Age","MedicalCondition","Category");
        for(Patients i: patients){
            i.displayDetails();
        }
        }
    }
    //choice 2: display all available beds
    public static void reportAvaiableBeds(String[][]beds){
        System.out.println("---Available Beds---");
        for(int i=0; i< beds.length; i++){
        for(int j = 0; j< beds[i].length;j++){
        if(!beds[i][j].contains("Occupied")){
            System.out.println(beds[i][j]);
        }
       }
      }
    }
    //choice 3:display all occupied beds
    public static void reportOccupiedBeds(String[][]beds){
        System.out.println("---Occupied beds---");
        for(int i=0 ; i< beds.length; i++){
            for(int j =0; j< beds[i].length; j++){
               if(beds[i][j].contains("Occupied")){
                   System.out.println(beds[i][j]);
               }
            }
        }
    }
    //choice 4: total number of occupied beds
    public static void reportTotalPatients(ArrayList<Patients> patients){
        System.out.println("Total Registered patients: " +patients.size());
    }
    
    //choice 5: display total number of occupied beds
    public static void reportTotalOccupiedBeds (String[][]beds){
        int occupied=0;
        for(int i=0; i< beds.length; i++){
            for(int j=0; j< beds[i].length; j++){
                if(beds[i][j].contains("Occupied")){
                    occupied++;
                }
            }
        }
        System.out.println("Total Occupied Beds: " + occupied);
    }
    //choice 6: display ward occupancy percentage
    public static void reportOccupancyPercentage(String[][]beds){
        int occupied=0;
        int totalBeds= beds.length * beds[0].length;
        for(int i =0 ; i< beds.length; i++){
            for(int j=0; j< beds[i].length; j++){
                if(beds[i][j].contains("Occupied")){
                    occupied++;
                }
            }
        }
        double percentage= (occupied *100.00)/totalBeds;
        System.out.printf("Ward Occupancy : %.2f%%\n", percentage);
    }
}
