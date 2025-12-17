package com.schoolproject.api;

import com.schoolproject.database.DatabaseManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Set;

public class StateInfoService {
    
    public void enrichDatabaseWithStateInfo() {
        System.out.println("Enriching data with API information...");
        
        try {
            DatabaseManager dbManager = new DatabaseManager();
            Connection conn = dbManager.getConnection();
            
            Set<String> stateCodes = getStateCodesFromDatabase(conn);
            
            System.out.println("Found states for enrichment: " + stateCodes.size());
            
            ApiClient apiClient = new ApiClient();
            
            for (String stateCode : stateCodes) {
                System.out.println("Processing state code: " + stateCode);
                
                var populationData = apiClient.getStatePopulation(stateCode);
                var areaData = apiClient.getStateArea(stateCode);
                
                System.out.println("Population: " + populationData.get("population"));
                System.out.println("Area: " + areaData.get("area_sq_km"));
                System.out.println("---");
            }
            
            System.out.println("Data enrichment completed.");
            
        } catch (Exception e) {
            System.out.println("Error enriching data: " + e.getMessage());
        }
    }
    
    private Set<String> getStateCodesFromDatabase(Connection conn) {
        Set<String> stateCodes = new HashSet<>();
        
        try {
            String query = "SELECT DISTINCT c.name as county FROM counties c LIMIT 5";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                String county = rs.getString("county");
                String stateCode = mapCountyToStateCode(county);
                if (stateCode != null) {
                    stateCodes.add(stateCode);
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error getting state codes: " + e.getMessage());
        }
        
        return stateCodes;
    }
    
    private String mapCountyToStateCode(String county) {
        if (county.contains("Fresno") || county.contains("Contra Costa") || 
            county.contains("El Dorado") || county.contains("Glenn") ||
            county.contains("Los Angeles") || county.contains("San Diego")) {
            return "06";
        }
        return null;
    }
}