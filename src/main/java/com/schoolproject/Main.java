package com.schoolproject;

import com.schoolproject.api.ApiClient;
import com.schoolproject.api.StateInfoService;
import com.schoolproject.api.WebScraper;
import com.schoolproject.csv.CSVParser;
import com.schoolproject.database.DatabaseManager;
import com.schoolproject.model.School;
import com.schoolproject.visualization.ChartController;
import javafx.application.Application;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

public class Main extends Application {
    
    private static ChartController chartController;
    
    public static void main(String[] args) {
        System.out.println("School Data Analysis Project");
        
        try {
            String csvFilePath = "src/main/resources/data/Школы.csv";
            
            System.out.println("1. Parsing CSV file...");
            CSVParser parser = new CSVParser();
            List<School> schools = parser.parseSchools(csvFilePath);
            System.out.println("Loaded " + schools.size() + " schools");
            
            System.out.println("2. Creating database...");
            DatabaseManager dbManager = new DatabaseManager();
            dbManager.insertSchools(schools);
            System.out.println("Database created successfully");
            
            System.out.println("3. Executing SQL queries...");
            performQueries(dbManager);
            
            System.out.println("4. Enriching data with API information...");
            demonstrateApiIntegration();
            
            System.out.println("5. Demonstrating web scraping...");
            demonstrateWebScraping();
            
            System.out.println("6. Launching JavaFX for charts...");
            chartController = new ChartController();
            launch(args);
            
            dbManager.close();
            System.out.println("Project completed successfully!");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void start(Stage primaryStage) {
        System.out.println("JavaFX application started. Creating charts...");
        
        chartController.showAverageStudentsChart();
        chartController.showExpenditureChart();
        chartController.showMathScoreChart();
        
        System.out.println("All charts created. Close chart windows when done.");
    }
    
    private static void performQueries(DatabaseManager dbManager) throws SQLException {
        System.out.println("Query 1: Average expenditure in Fresno, Contra Costa, El Dorado, Glenn where expenditure > 10");
        String query1 = "SELECT c.name, AVG(s.expenditure) as avg_exp FROM schools s JOIN counties c ON s.county_id = c.id WHERE c.name IN ('Fresno', 'Contra Costa', 'El Dorado', 'Glenn') AND s.expenditure > 10 GROUP BY c.name";
        
        var stmt1 = dbManager.getConnection().createStatement();
        var rs1 = stmt1.executeQuery(query1);
        while (rs1.next()) {
            System.out.println(rs1.getString("name") + ": $" + String.format("%.2f", rs1.getDouble("avg_exp")));
        }
        
        System.out.println("Query 2: Best schools by math score in student ranges");
        String query2a = "SELECT name, students, math_score FROM schools WHERE students BETWEEN 5000 AND 7500 ORDER BY math_score DESC LIMIT 1";
        
        var stmt2a = dbManager.getConnection().createStatement();
        var rs2a = stmt2a.executeQuery(query2a);
        if (rs2a.next()) {
            System.out.println("5000-7500 students: " + rs2a.getString("name") + " (Math score: " + rs2a.getDouble("math_score") + ")");
        }
        
        String query2b = "SELECT name, students, math_score FROM schools WHERE students BETWEEN 10000 AND 11000 ORDER BY math_score DESC LIMIT 1";
        
        var stmt2b = dbManager.getConnection().createStatement();
        var rs2b = stmt2b.executeQuery(query2b);
        if (rs2b.next()) {
            System.out.println("10000-11000 students: " + rs2b.getString("name") + " (Math score: " + rs2b.getDouble("math_score") + ")");
        }
    }
    
    private static void demonstrateApiIntegration() {
        ApiClient apiClient = new ApiClient();
        apiClient.demonstrateAPIUsage();
        
        StateInfoService stateService = new StateInfoService();
        stateService.enrichDatabaseWithStateInfo();
    }
    
    private static void demonstrateWebScraping() {
        WebScraper scraper = new WebScraper();
        scraper.demonstrateScraping();
        
        System.out.println("Web scraping demonstration completed.");
        System.out.println("This fulfills requirement 4.2: Web scraping for additional information");
    }
}