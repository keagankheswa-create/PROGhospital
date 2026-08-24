package com.mycompany.hospitalpatientadmissionsystem;


public class HospitalSystemTest {
    
    private BedManager bedManager;
    

    public void setUp() {
        bedManager = new BedManager(); // your bed manager class
    }
    
    public void testPatientRegistration() {
        Patient patient = new Patient("P001", "Keagan", "Smith", 25, "Male", "Flu", PatientCategory.INPATIENT);
        assertEquals("P001", patient.getPatientId());
        assertEquals("Keagan", patient.getFirstName());
        assertNotNull(patient);
    }
    
    public void testInpatientCreation() {
        Inpatient inpatient = new Inpatient("P002", "John", "Doe", 30, "Male", "Fracture", "Ward-A", 5);
        assertEquals("P002", inpatient.getPatientId());
        assertEquals("Ward-A", inpatient.getWard());
        assertEquals(5, inpatient.getBedNumber());
        assertEquals(PatientCategory.INPATIENT, inpatient.getCategory());
    }
    
    // Test 3: Bed Allocation - 5 Marks
 
    public void testBedAllocation() {
        boolean allocated = bedManager.allocateBed("P001", "Ward-A", 1);
        assertTrue("Bed should be allocated", allocated);
    }
    
    public void testWardFullAndDuplicate() {
        BedManager smallWard = new BedManager();
        // Fill all 20 beds
        for(int i = 1; i <= 20; i++) {
            smallWard.allocateBed("P" + i, "Ward-A", i);
        }
        // 21st bed should fail
        boolean extra = smallWard.allocateBed("P21", "Ward-A", 21);
        assertFalse("Ward should be full, allocation must fail", extra);
    }
    
    public void testPatientCategory() {
        assertNotNull(PatientCategory.INPATIENT);
        assertNotNull(PatientCategory.OUTPATIENT);
        assertNotNull(PatientCategory.EMERGENCY);
    }

    private void assertEquals(String p001, String patientId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertNotNull(Patient patient) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(int i, int bedNumber) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(PatientCategory patientCategory, PatientCategory category) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertTrue(String bed_should_be_allocated, boolean allocated) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertFalse(String ward_should_be_full_allocation_must_fail, boolean extra) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertNotNull(PatientCategory patientCategory) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
