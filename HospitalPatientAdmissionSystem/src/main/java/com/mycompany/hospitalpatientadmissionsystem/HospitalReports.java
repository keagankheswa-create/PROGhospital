package com.mycompany.hospitalpatientadmissionsystem;

public class HospitalReports {

    private Patient[] patients; // your 1D array of patients
    private int patientCount; // how many registered
    private int[][] beds; // your 4x5 ward array from Feature 2

    public HospitalReports(Patient[] patients, int count, int[][] beds) {
        this.patients = patients;
        this.patientCount = count;
        this.beds = beds;
    }

    // 1. Patient Report - 5 Marks
    public void generatePatientReport() {
        System.out.println("\n--- ALL REGISTERED PATIENTS ---");
        if (patientCount == 0) {
            System.out.println("No patients registered.");
            return;
        }
        // Sorting by Patient ID - requirement for rubric
        // Simple bubble sort using nested loops
        for (int i = 0; i < patientCount - 1; i++) {
            for (int j = 0; j < patientCount - i - 1; j++) {
                if (patients[j].getPatientId().compareTo(patients[j+1].getPatientId()) > 0) {
                    Patient temp = patients[j];
                    patients[j] = patients[j+1];
                    patients[j+1] = temp;
                }
            }
        }

        for (int i = 0; i < patientCount; i++) {
            patients[i].displayDetails(); // uses your overridden method
            System.out.println("--------------------");
        }
    }

    // 2. Bed Occupancy Report - 5 Marks
    public void generateBedOccupancyReport() {
        int occupied = 0;
        int totalBeds = 20; // 4*5

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (beds[i][j]!= 0) {
                    occupied++;
                }
            }
        }

        int available = totalBeds - occupied;
        double occupancyRate = (occupied / (double) totalBeds) * 100;

        System.out.println("\n--- BED OCCUPANCY REPORT ---");
        System.out.println("Total Beds: " + totalBeds);
        System.out.println("Occupied Beds: " + occupied);
        System.out.println("Available Beds: " + available);
        System.out.println("Total Registered Patients: " + patientCount);
        System.out.printf("Occupancy Percentage: %.2f%%\n", occupancyRate);

        // For the rubric - display which beds are occupied
        System.out.println("\nAvailable Beds List:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (beds[i][j] == 0) {
                    System.out.print("B" + ((i*5)+j+1) + " ");
                }
            }
        }
    }
}
