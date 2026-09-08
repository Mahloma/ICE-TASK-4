package com.campus.lab;

public class UndergraduateStudent extends Student {
    private String course;
    private Integer computerNumber;

    public UndergraduateStudent(String studentNumber, String studentName,
                                StudentType studentType, String course) {
        super(studentNumber, studentName, studentType);
        this.course = course;
        this.computerNumber = null;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Integer getComputerNumber() {
        return computerNumber;
    }

    public void setComputerNumber(Integer computerNumber) {
        this.computerNumber = computerNumber;
    }

    @Override
    public String toString() {
        String computer = computerNumber == null
                ? "Not allocated"
                : String.valueOf(computerNumber);

        return String.format(
                "Student Number: %s | Name: %s | Type: %s | Course: %s | Computer: %s",
                getStudentNumber(), getStudentName(), getStudentType(),
                course, computer
        );
    }
}
