package com.schoolproject.visualization;

import com.schoolproject.database.DatabaseManager;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class ChartController {
    
    private DatabaseManager dbManager;
    
    public ChartController() {
        try {
            this.dbManager = new DatabaseManager();
        } catch (Exception e) {
            System.err.println("Error creating DatabaseManager in ChartController: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void showAverageStudentsChart() {
        Map<String, Double> data = getDataFromQuery(
            "SELECT c.name, AVG(s.students) as avg_students " +
            "FROM schools s JOIN counties c ON s.county_id = c.id " +
            "GROUP BY c.name HAVING AVG(s.students) > 0 " +
            "ORDER BY avg_students DESC LIMIT 10",
            "name", "avg_students"
        );
        
        showBarChart("Среднее количество студентов в 10 округах", 
                    "Округ", "Студенты", data);
    }
    
    public void showExpenditureChart() {
        Map<String, Double> data = getDataFromQuery(
            "SELECT c.name, AVG(s.expenditure) as avg_exp " +
            "FROM schools s JOIN counties c ON s.county_id = c.id " +
            "WHERE c.name IN ('Fresno', 'Contra Costa', 'El Dorado', 'Glenn') " +
            "AND s.expenditure > 10 GROUP BY c.name",
            "name", "avg_exp"
        );
        
        showBarChart("Средние расходы (expenditure > 10)", 
                    "Округ", "Расходы ($)", data);
    }
    
    public void showMathScoreChart() {
        Map<String, Double> mathData = new HashMap<>();
        
        addMathScoreData(mathData, 5000, 7500);
        addMathScoreData(mathData, 10000, 11000);
        
        showBarChart("Лучшие школы по математике", 
                    "Диапазон студентов", "Балл по математике", mathData);
    }
    
    private Map<String, Double> getDataFromQuery(String sql, String keyColumn, String valueColumn) {
        Map<String, Double> result = new HashMap<>();
        
        try {
            PreparedStatement stmt = dbManager.getConnection().prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                result.put(rs.getString(keyColumn), rs.getDouble(valueColumn));
            }
            
        } catch (Exception e) {
            System.err.println("Error executing query: " + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }
    
    private void addMathScoreData(Map<String, Double> data, int min, int max) {
        String sql = "SELECT s.math_score FROM schools s " +
                    "WHERE s.students BETWEEN ? AND ? " +
                    "ORDER BY s.math_score DESC LIMIT 1";
        
        try {
            PreparedStatement stmt = dbManager.getConnection().prepareStatement(sql);
            stmt.setInt(1, min);
            stmt.setInt(2, max);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                data.put(min + "-" + max, rs.getDouble("math_score"));
            }
            
        } catch (Exception e) {
            System.err.println("Error getting math scores: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void showBarChart(String title, String xLabel, String yLabel, Map<String, Double> data) {
        Stage stage = new Stage();
        stage.setTitle(title);
        
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        
        chart.setTitle(title);
        xAxis.setLabel(xLabel);
        yAxis.setLabel(yLabel);
        
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        
        for (Map.Entry<String, Double> entry : data.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }
        
        chart.getData().add(series);
        
        Scene scene = new Scene(chart, 800, 600);
        stage.setScene(scene);
        stage.show();
    }
}