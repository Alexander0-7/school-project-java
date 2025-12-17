package com.schoolproject.model;

public class School {
    private int id;
    private String district;
    private String name;
    private String county;
    private String grades;
    private int students;
    private double teachers;
    private double calworks;
    private double lunch;
    private int computers;
    private double expenditure;
    private double income;
    private double english;
    private double readScore;
    private double mathScore;

    public School(int id, String district, String name, String county, 
                  String grades, int students, double teachers, 
                  double calworks, double lunch, int computers, 
                  double expenditure, double income, double english, 
                  double readScore, double mathScore) {
        this.id = id;
        this.district = district;
        this.name = name;
        this.county = county;
        this.grades = grades;
        this.students = students;
        this.teachers = teachers;
        this.calworks = calworks;
        this.lunch = lunch;
        this.computers = computers;
        this.expenditure = expenditure;
        this.income = income;
        this.english = english;
        this.readScore = readScore;
        this.mathScore = mathScore;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCounty() { return county; }
    public int getStudents() { return students; }
    public double getExpenditure() { return expenditure; }
    public double getMathScore() { return mathScore; }
    public String getDistrict() { return district; }
    public double getTeachers() { return teachers; }
    public double getCalworks() { return calworks; }
    public double getLunch() { return lunch; }
    public int getComputers() { return computers; }
    public double getIncome() { return income; }
    public double getEnglish() { return english; }
    public double getReadScore() { return readScore; }
    public String getGrades() { return grades; }

    @Override
    public String toString() {
        return String.format("School{name='%s', county='%s', students=%d, math=%.1f}", 
                            name, county, students, mathScore);
    }
}