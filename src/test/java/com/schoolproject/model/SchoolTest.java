package com.schoolproject.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class SchoolTest {
    
    @Test
    void testSchoolCreation() {
        School school = new School(
            1, "75119", "Sunol Glen Unified", "Alameda",
            "KK-08", 195, 10.9, 0.51, 2.04, 67,
            6384.91, 22.69, 0, 691.6, 690
        );
        
        assertEquals(1, school.getId());
        assertEquals("Sunol Glen Unified", school.getName());
        assertEquals("Alameda", school.getCounty());
        assertEquals(195, school.getStudents());
        assertEquals(690, school.getMathScore(), 0.01);
        assertEquals("75119", school.getDistrict());
        assertEquals(10.9, school.getTeachers(), 0.01);
        assertEquals(0.51, school.getCalworks(), 0.01);
        assertEquals(2.04, school.getLunch(), 0.01);
        assertEquals(67, school.getComputers());
        assertEquals(6384.91, school.getExpenditure(), 0.01);
        assertEquals(22.69, school.getIncome(), 0.01);
        assertEquals(0, school.getEnglish(), 0.01);
        assertEquals(691.6, school.getReadScore(), 0.01);
        assertEquals("KK-08", school.getGrades());
    }
    
    @Test
    void testToString() {
        School school = new School(
            1, "75119", "Test School", "Test County",
            "KK-08", 100, 5.0, 10.0, 20.0, 50,
            5000.0, 15.0, 5.0, 600.0, 610.0
        );
        
        String result = school.toString();
        assertTrue(result.contains("Test School"));
        assertTrue(result.contains("Test County"));
        assertTrue(result.contains("students=100"));
        assertTrue(result.contains("math="));
    }
}