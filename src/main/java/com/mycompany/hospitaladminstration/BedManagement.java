/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitaladminstration;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author thand
 */
public class BedManagement {
    private  static String[][]beds = new String[4][5];
    private static Scanner scanner = new Scanner(System.in);
   public static String[][]getBeds(){
       return beds;
   }
    //constructor
    public static void initializeBeds(){
        int count= 1;
        for(int i=0; i <4;i++){
            for(int j = 0; j<5;j++){
                beds[i][j]= "B"+ String.format("%02d",count);
                count++;
            }
        }
    }
    //Bed managenet menu
    public static void bedMenu(ArrayList<Patients>patients){
        int choice=0;
        while(choice !=6){
        System.out.println("---Bed Management Menu---");
        System.out.println("1.Allocate Bed");
        System.out.println("2.Release Bed");
        System.out.println("3.Display Ward Layout");
        System.out.println("4.Display Available Beds");
        System.out.println("5.Display Occupied Beds");
        System.out.println("6.Back to main menu");
        System.out.print("Enter choice: ");
        
        if(scanner.hasNextInt()){
            choice=scanner.nextInt();
            scanner.nextLine();
        }else{
            System.out.println("Invalid input.Please enter a number.");
            scanner.nextLine();
            continue;
        }
        if(choice==1){
            System.out.print("Enter Patient ID: ");
            String id=scanner.nextLine();
            
            boolean found= false;
            for(Patients i : patients){
                if(i.getPatientID().equalsIgnoreCase(id)){
                    allocateBed(i);
                   found=true;
                    break;
                }
            }
            if(!found){
                System.out.println("Patient not found");
            }
        }else if(choice==2){
            System.out.print("Enter Patient ID to release bed: ");
            String id=scanner.nextLine();
             for(Patients i : patients){
                if(i.getPatientID().equalsIgnoreCase(id)){
            releaseBed(i);
            break;
                }
             }
        }else if(choice==3){
           displayWardLayout();
        }else if(choice==4){
           displayAvailableBeds();
        }else if(choice==5){
        displayOccupiedBeds();
        }
        }
    }
            
            
//allocate bed
    public static void allocateBed(Patients patient){
        if(patient.getCategory() !=PatientCategory.INPATIENT){
            System.out.println("Only inpatients can be allocated a bed");
            return;
        }
        //check if ID is already assigned to a bed
        for(int i=0; i<4;i++){
            for(int j=0; j<5;j++){
            if(beds[i][j].contains(patient.getPatientID())){
                System.out.println("This ID number is already assigned to " +beds[i][j] + "it can not be assigned to another bed");
                return;
            }
            }
        }
        for(int i=0; i<4;i++){
            for(int j=0; j<5;j++){
            if(!beds[i][j].contains("Occupied")){
                
                String wardNumber = "Ward " + (i + 1);
                String bedNumber =  beds[i][j].substring(0,3);
                
                beds[i][j]=beds[i][j] + "(Occupied by " + patient.getPatientID()+ ")";
                
                Inpatient inpatient=(Inpatient)patient;
                inpatient.setWardNumber(wardNumber);
                inpatient.setBedNumber(bedNumber);
                
                System.out.println("Bed allocated successfully");
                System.out.println("Bed allocated : " + "Patient ID: " +patient.getPatientID()  );
                System.out.println(" Ward number:  "+ wardNumber);
                System.out.println("Bed Number:" + bedNumber);
                return;
            }
            }
        }
        System.out.println("no beds available");
    }
    public static void releaseBed(Patients patient){
        for(int i=0; i<4;i++){
            for(int j=0; j<5;j++){
                if (beds[i][j].contains(patient.getPatientID())){
                    beds[i][j] = beds[i][j].substring(0,3);
                    if(patient instanceof Inpatient){
                        Inpatient inpatient=(Inpatient) patient;
                        inpatient.setWardNumber("Not assigned");
                         inpatient.setBedNumber("Not assigned");
                    }
                    System.out.println("Bed released for patient " +patient.getPatientID());
                    return;
                }
            }
        }
        System.out.print("Patient not found on any bed.");
    }
    public static void displayWardLayout(){
        System.out.println("---Ward Layout--");
        
        for(int i=0 ; i <4 ; i++){
            for(int j=0 ; j<5 ;j++){
                System.out.printf("%-25s", beds[i][j]); 
            }
            System.out.println();
        }
    }
    public static void displayAvailableBeds(){
        System.out.println("Available beds: ");
        for(int i=0 ;i<4 ;i++){
            for(int j=0 ;j<5 ;j++){
                if(!beds[i][j].contains("Occupied")){
                    System.out.println(beds[i][j]);
                }
            }
        }
    }
    public static void displayOccupiedBeds(){
        System.out.println("Occupied beds : ");
        for(int i=0; i<4 ; i++){
            for(int j=0; j<5 ;j++){
                if(beds[i][j].contains("Occupied")){
                    System.out.println(beds[i][j]);
                }
            }
        }
    }

    static void releaseBed(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
