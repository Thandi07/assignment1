/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospitaladminstration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
/**
 *
 * @author thand
 */
public class HospitalAdministrationTestTest {
    
    public HospitalAdministrationTestTest() {
    }

    
    @Test
    public void testRegisterPatient(){
        Patients patient= new Patients("1478963214789","Mahlatse","khumalo",22,"Male","flu", PatientCategory.OUTPATIENT);
    assertNotNull(patient);
    assertEquals("1478963214789", patient.getPatientID());
    assertEquals("khumalo", patient.getLastName());
    }
    @Test
    public void testSearchPatientByID(){
        Patients patient= new Patients("1478963214789","Mahlatse","khumalo",22,"Male","flu", PatientCategory.OUTPATIENT);
    assertEquals("1478963214789", patient.getPatientID());
    
    }
    @Test
    public void testUpdatePatientDetails(){
        Patients patient= new Patients("1478963214789","Mahlatse","khumalo",22,"Male","flu", PatientCategory.OUTPATIENT);
    patient.setFirstName("Amo");
    patient.setLastName("Mako");
    patient.setAge(40);
    patient.setGender("Female");
    patient.setMedicalCondition("Asthma");
    patient.setCategory(PatientCategory.INPATIENT);
    
    assertEquals("Amo" , patient.getFirstName());
    assertEquals("mako", patient.getLastName());
    assertEquals(40, patient.getAge());
    assertEquals("Female", patient.getGender());
    assertEquals("Asthma", patient.getMedicalCondition());
    assertEquals(PatientCategory.INPATIENT, patient.getCategory());
    }
      @Test
    public void testDeletePatient(){
        ArrayList<Patients> patients= new ArrayList<>();
    
        Patients patient= new Patients("1478963214789","Mahlatse","khumalo",22,"Male","flu", PatientCategory.OUTPATIENT);
        patients.add(patient);
        assertEquals(1,patients.size());
        patients.remove(patient);
        assertEquals(0,patients.size());
}
    @Test
    public void testAllocateBed(){
        BedManagement.initializeBeds();
          Patients patient= new Inpatient("147852369874","Mahlatse","khumalo",22,"Male","flu", PatientCategory.INPATIENT ,"not assigned", "not assigned");
    BedManagement.allocateBed(patient);
    String[][]beds= BedManagement.getBeds();
    assertTrue(beds[0][0].contains("147852369874"));
    assertTrue(beds[0][0].contains("Occupied"));
    }
    
       @Test
    public void testDuplicatePatientID(){
        ArrayList<Patients> patients= new ArrayList<>();
    
        Patients patient1= new Patients("1478963214789","Mahlatse","khumalo",22,"Male","flu", PatientCategory.OUTPATIENT);
        Patients patient2= new Patients("1478963214789","Llyods","aphane",42,"Female","flu", PatientCategory.OUTPATIENT);
        patients.add(patient1);
        boolean duplicate=false;
        for(Patients i : patients){
            if(i.getPatientID().equals(patient2.getPatientID())){
                duplicate= true;
                break;
            }
        }
        assertTrue(duplicate);
    }
    @Test
    public void testPreventAllocatingOccupiedBed(){
        BedManagement.initializeBeds();
        Patients patient1= new Inpatient("1478963214789","Mahlatse","khumalo",22,"Male","flu", PatientCategory.INPATIENT, "not assigned", "not assigned");
        Patients patient2= new Inpatient("1478963214563","Llyods","aphane",42,"Female","flu", PatientCategory.INPATIENT, "not assigned", "not assigned");
    BedManagement.allocateBed(patient1);
    BedManagement.allocateBed(patient2);
    String[][]beds= BedManagement.getBeds();
    assertTrue(beds[0][0].contains("1478963214789"));
     assertTrue(beds[0][1].contains("1478963214563"));
     
     assertFalse(beds[0][0].contains("1478963214563"));
    }
    @Test
    public void testNoBedAvailable(){
        BedManagement.initializeBeds();
        for(int i=1; i<=20;i++){
        String id=String.format("%013d",i);
       Patients patient= new Inpatient(id,"Patient","Test",22,"Male","flu", PatientCategory.INPATIENT, "not assigned", "not assigned"); 
    BedManagement.allocateBed(patient);
        }
    Patients extraPatient= new Inpatient("2587412369012","extra","patient",72,"Female","flue", PatientCategory.INPATIENT, "not assigned", "not assigned"); 
    BedManagement.allocateBed(extraPatient);
     String[][]beds = BedManagement.getBeds();
     
     int occupied=0;
     for(int i=0; i< beds.length; i++){
         for(int j=0; j< beds[i].length;j++){
             if(beds[i][j].contains("Occupied")){
                 occupied++;
             }
         }
     }
     assertEquals(20, occupied);
      for(int i=0; i< beds.length; i++){
         for(int j=0; j< beds[i].length;j++){
           assertFalse(beds[i][j].contains("2587412369012"));  
         }
    }
    }
     @Test
public void testSortPatientsBySurname() {

    ArrayList<Patients> patients = new ArrayList<>();
    Patients patient1 = new Patients("1234567890123","John","Zulu", 25, "Male", "Flu", PatientCategory.OUTPATIENT );
    Patients patient2 = new Patients("2345678901234", "Peter","Adams",30,"Male", "Asthma",  PatientCategory.OUTPATIENT);
    Patients patient3 = new Patients("3456789012345","Mary","Brown",28,"Female", "Headache",PatientCategory.OUTPATIENT);

    patients.add(patient1);
    patients.add(patient2);
    patients.add(patient3);

    // Sort by surname in descending order
    patients.sort((p1, p2) ->
    p2.getLastName().compareToIgnoreCase(p1.getLastName())
    );

    assertEquals("Zulu", patients.get(0).getLastName());
    assertEquals("Brown", patients.get(1).getLastName());
    assertEquals("Adams", patients.get(2).getLastName());
}
}
