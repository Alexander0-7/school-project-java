package com.schoolproject;

import com.schoolproject.csv.CSVParser;
import com.schoolproject.database.DatabaseManager;
import com.schoolproject.model.School;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("School Data Analysis Project");
        System.out.println("============================");
        
        try {
            String csvFilePath = "src/main/resources/data/Школы.csv";
            
            System.out.println("1. Parsing CSV file...");
            CSVParser parser = new CSVParser();
            List<School> schools = parser.parseSchools(csvFilePath);
            System.out.println("   Parsed " + schools.size() + " schools");
            
            System.out.println("2. Creating database...");
            DatabaseManager dbManager = new DatabaseManager();
            dbManager.insertSchools(schools);
            System.out.println("   Database created successfully");
            
            System.out.println("3. Performing SQL queries...");
            performQueries(dbManager);
            
            dbManager.close();
            System.out.println("\nProject completed successfully!");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void performQueries(DatabaseManager dbManager) throws SQLException {
        System.out.println("\n   Query 1: Average expenditure in Fresno, Contra Costa, El Dorado, Glenn");
        String query1 = """
            SELECT c.name, AVG(s.expenditure) as avg_exp
            FROM schools s
            JOIN counties c ON s.county_id = c.id
            WHERE c.name IN ('Fresno', 'Contra Costa', 'El Dorado', 'Glenn') 
              AND s.expenditure > 10
            GROUP BY c.name
        """;
        
        var stmt1 = dbManager.getConnection().createStatement();
        var rs1 = stmt1.executeQuery(query1);
        while (rs1.next()) {
            System.out.println("      " + rs1.getString("name") + ": $" + 
                             String.format("%.2f", rs1.getDouble("avg_exp")));
        }
        
        System.out.println("\n   Query 2: Top math schools in student ranges");
        String query2a = """
            SELECT name, students, math_score 
            FROM schools 
            WHERE students BETWEEN 5000 AND 7500
            ORDER BY math_score DESC 
            LIMIT 1
        """;
        
        var stmt2a = dbManager.getConnection().createStatement();
        var rs2a = stmt2a.executeQuery(query2a);
        if (rs2a.next()) {
            System.out.println("      5000-7500 students: " + rs2a.getString("name") + 
                             " (Math: " + rs2a.getDouble("math_score") + ")");
        }
        
        String query2b = """
            SELECT name, students, math_score 
            FROM schools 
            WHERE students BETWEEN 10000 AND 11000
            ORDER BY math_score DESC 
            LIMIT 1
        """;
        
        var stmt2b = dbManager.getConnection().createStatement();
        var rs2b = stmt2b.executeQuery(query2b);
        if (rs2b.next()) {
            System.out.println("      10000-11000 students: " + rs2b.getString("name") + 
                             " (Math: " + rs2b.getDouble("math_score") + ")");
        }
    }
}