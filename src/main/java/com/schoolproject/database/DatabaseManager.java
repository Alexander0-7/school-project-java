package com.schoolproject.database;

import com.schoolproject.model.School;
import java.sql.*;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:schools.db";
    private Connection connection;
    
    public DatabaseManager() throws SQLException {
        this.connection = DriverManager.getConnection(DB_URL);
        initializeDatabase();
    }
    
    private void initializeDatabase() throws SQLException {
        String createCountiesTable = """
            CREATE TABLE IF NOT EXISTS counties (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT UNIQUE NOT NULL,
                state TEXT
            )
        """;
        
        String createSchoolsTable = """
            CREATE TABLE IF NOT EXISTS schools (
                id INTEGER PRIMARY KEY,
                district TEXT,
                name TEXT NOT NULL,
                county_id INTEGER,
                grades TEXT,
                students INTEGER,
                teachers REAL,
                calworks REAL,
                lunch REAL,
                computers INTEGER,
                expenditure REAL,
                income REAL,
                english REAL,
                read_score REAL,
                math_score REAL,
                FOREIGN KEY (county_id) REFERENCES counties(id)
            )
        """;
        
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createCountiesTable);
            stmt.execute(createSchoolsTable);
        }
    }
    
    public void insertSchools(List<School> schools) throws SQLException {
        String insertCounty = "INSERT OR IGNORE INTO counties (name) VALUES (?)";
        String getCountyId = "SELECT id FROM counties WHERE name = ?";
        
        String insertSchool = """
            INSERT OR REPLACE INTO schools 
            (id, district, name, county_id, grades, students, teachers, 
             calworks, lunch, computers, expenditure, income, english, 
             read_score, math_score) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        connection.setAutoCommit(false);
        
        try (PreparedStatement countyStmt = connection.prepareStatement(insertCounty);
             PreparedStatement getCountyStmt = connection.prepareStatement(getCountyId);
             PreparedStatement schoolStmt = connection.prepareStatement(insertSchool)) {
            
            for (School school : schools) {
                countyStmt.setString(1, school.getCounty());
                countyStmt.executeUpdate();
                
                getCountyStmt.setString(1, school.getCounty());
                ResultSet rs = getCountyStmt.executeQuery();
                int countyId = rs.next() ? rs.getInt("id") : -1;
                
                schoolStmt.setInt(1, school.getId());
                schoolStmt.setString(2, school.getDistrict());
                schoolStmt.setString(3, school.getName());
                schoolStmt.setInt(4, countyId);
                schoolStmt.setString(5, school.getGrades());
                schoolStmt.setInt(6, school.getStudents());
                schoolStmt.setDouble(7, school.getTeachers());
                schoolStmt.setDouble(8, school.getCalworks());
                schoolStmt.setDouble(9, school.getLunch());
                schoolStmt.setInt(10, school.getComputers());
                schoolStmt.setDouble(11, school.getExpenditure());
                schoolStmt.setDouble(12, school.getIncome());
                schoolStmt.setDouble(13, school.getEnglish());
                schoolStmt.setDouble(14, school.getReadScore());
                schoolStmt.setDouble(15, school.getMathScore());
                schoolStmt.executeUpdate();
            }
            
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}