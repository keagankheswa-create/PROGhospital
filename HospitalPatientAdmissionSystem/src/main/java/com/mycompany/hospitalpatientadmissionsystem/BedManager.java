package com.mycompany.hospitalpatientadmissionsystem;

public class BedManager {

    private Patient[][] beds;

    public BedManager() {
        beds = new Patient[4][5];
    }

    // Allocate a patient to a bed
    public boolean allocateBed(Patient patient, int row, int column) {

        if (row < 0 || row >= 4 || column < 0 || column >= 5) {
            return false;
        }

        if (beds[row][column] != null) {
            return false;
        }

        beds[row][column] = patient;
        return true;
    }

    // Release a bed
    public boolean releaseBed(int row, int column) {

        if (row < 0 || row >= 4 || column < 0 || column >= 5) {
            return false;
        }

        if (beds[row][column] == null) {
            return false;
        }

        beds[row][column] = null;
        return true;
    }

    // Check if a bed is occupied
    public boolean isOccupied(int row, int column) {

        if (row < 0 || row >= 4 || column < 0 || column >= 5) {
            return false;
        }

        return beds[row][column] != null;
    }

    // Count occupied beds
    public int getOccupiedBedCount() {

        int count = 0;

        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 5; column++) {

                if (beds[row][column] != null) {
                    count++;
                }
            }
        }

        return count;
    }

    // Count available beds
    public int getAvailableBedCount() {
        return 20 - getOccupiedBedCount();
    }

    // Display all beds
    public void displayBeds() {

        System.out.println("\n===== BED STATUS =====");

        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                int bedNumber = row * 5 + column + 1;

                if (beds[row][column] == null) {
                    System.out.println("Bed " + bedNumber + ": Available");
                } else {
                    System.out.println("Bed " + bedNumber + ": Occupied by "
                            + beds[row][column].getPatientId());
                }
            }
        }
    }

    boolean allocateBed(String p001, String wardA, int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
