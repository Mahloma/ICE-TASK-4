package com.campus.lab;

public class Laboratory {
    private final String[][] computers;
    private static final int ROWS = 3;
    private static final int COLUMNS = 4;
    private static final String AVAILABLE = "Available";

    public Laboratory() {
        computers = new String[ROWS][COLUMNS];
        initializeLab(computers);
    }

    // Demonstrates passing a two-dimensional array to a method.
    public void initializeLab(String[][] lab) {
        for (int row = 0; row < lab.length; row++) {
            for (int column = 0; column < lab[row].length; column++) {
                lab[row][column] = AVAILABLE;
            }
        }
    }

    // Uses the array length field rather than hard-coded loop limits.
    public void displayLab(String[][] lab) {
        System.out.println("\n================ COMPUTER LABORATORY ================");
        int computerNumber = 1;

        for (int row = 0; row < lab.length; row++) {
            for (int column = 0; column < lab[row].length; column++) {
                System.out.printf("Computer %2d: %-18s",
                        computerNumber, lab[row][column]);
                computerNumber++;

                if (column == lab[row].length - 1) {
                    System.out.println();
                } else {
                    System.out.print(" | ");
                }
            }
        }
        System.out.println("======================================================");
    }

    public boolean isValidComputerNumber(int computerNumber) {
        return computerNumber >= 1 && computerNumber <= getTotalComputers();
    }

    private int[] getPosition(int computerNumber) {
        int zeroBased = computerNumber - 1;
        int row = zeroBased / computers[0].length;
        int column = zeroBased % computers[0].length;
        return new int[]{row, column};
    }

    public boolean isAvailable(int computerNumber) {
        if (!isValidComputerNumber(computerNumber)) {
            return false;
        }

        int[] position = getPosition(computerNumber);
        return AVAILABLE.equals(computers[position[0]][position[1]]);
    }

    public boolean allocate(int computerNumber, UndergraduateStudent student) {
        if (student == null || !isValidComputerNumber(computerNumber)
                || !isAvailable(computerNumber)
                || student.getComputerNumber() != null) {
            return false;
        }

        int[] position = getPosition(computerNumber);
        computers[position[0]][position[1]] = student.getStudentNumber();
        student.setComputerNumber(computerNumber);
        return true;
    }

    public boolean release(int computerNumber) {
        if (!isValidComputerNumber(computerNumber) || isAvailable(computerNumber)) {
            return false;
        }

        int[] position = getPosition(computerNumber);
        String studentNumber = computers[position[0]][position[1]];

        computers[position[0]][position[1]] = AVAILABLE;
        return true;
    }

    public int findComputerForStudent(String studentNumber) {
        if (studentNumber == null) {
            return -1;
        }

        int computerNumber = 1;
        for (int row = 0; row < computers.length; row++) {
            for (int column = 0; column < computers[row].length; column++) {
                if (studentNumber.equalsIgnoreCase(computers[row][column])) {
                    return computerNumber;
                }
                computerNumber++;
            }
        }
        return -1;
    }

    public void releaseForStudent(UndergraduateStudent student) {
        if (student == null || student.getComputerNumber() == null) {
            return;
        }

        int computerNumber = student.getComputerNumber();
        if (isValidComputerNumber(computerNumber)) {
            int[] position = getPosition(computerNumber);
            computers[position[0]][position[1]] = AVAILABLE;
        }
        student.setComputerNumber(null);
    }

    public int getTotalComputers() {
        int total = 0;
        for (String[] row : computers) {
            total += row.length;
        }
        return total;
    }

    public int getOccupiedComputers() {
        int occupied = 0;

        for (int row = 0; row < computers.length; row++) {
            for (int column = 0; column < computers[row].length; column++) {
                if (!AVAILABLE.equals(computers[row][column])) {
                    occupied++;
                }
            }
        }
        return occupied;
    }

    public int getAvailableComputers() {
        return getTotalComputers() - getOccupiedComputers();
    }

    public double getUtilisationPercentage() {
        if (getTotalComputers() == 0) {
            return 0.0;
        }

        return (getOccupiedComputers() * 100.0) / getTotalComputers();
    }

    public String[][] getComputers() {
        return computers;
    }
}
