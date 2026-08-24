package com.mycompany.hospitalpatientadmissionsystem;

public class Inpatient extends Patient {

    private String ward;
    private int bedNumber;

    public Inpatient(String patientId, String firstName, String lastName,
                     int age, String gender, String medicalCondition,
                     String ward, int bedNumber) {

        super(patientId, firstName, lastName, age, gender,
              medicalCondition, PatientCategory.INPATIENT);

        this.ward = ward;
        this.bedNumber = bedNumber;
    }

    public String getWard() {
        return ward;
    }

    public int getBedNumber() {
        return bedNumber;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public void setBedNumber(int bedNumber) {
        this.bedNumber = bedNumber;
    }

    @Override
    public String toString() {
        return "Patient ID: " + getPatientId()
                + ", Name: " + getFirstName() + " " + getLastName()
                + ", Age: " + getAge()
                + ", Gender: " + getGender()
                + ", Condition: " + getMedicalCondition()
                + ", Category: " + getCategory()
                + ", Ward: " + ward
                + ", Bed: " + bedNumber;
    }
}