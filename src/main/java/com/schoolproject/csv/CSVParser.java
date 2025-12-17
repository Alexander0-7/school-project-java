package com.schoolproject.csv;

import com.schoolproject.model.School;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVParser {
    
    public List<School> parseSchools(String filePath) throws IOException, CsvException {
        List<School> schools = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<String[]> rows = reader.readAll();
            
            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                
                try {
                    School school = new School(
                        Integer.parseInt(row[0].replace("\"", "")),
                        row[1].replace("\"", ""),
                        row[2].replace("\"", ""),
                        row[3].replace("\"", ""),
                        row[4].replace("\"", ""),
                        Integer.parseInt(row[5].replace("\"", "")),
                        Double.parseDouble(row[6].replace("\"", "")),
                        Double.parseDouble(row[7].replace("\"", "")),
                        Double.parseDouble(row[8].replace("\"", "")),
                        Integer.parseInt(row[9].replace("\"", "")),
                        Double.parseDouble(row[10].replace("\"", "")),
                        Double.parseDouble(row[11].replace("\"", "")),
                        Double.parseDouble(row[12].replace("\"", "")),
                        Double.parseDouble(row[13].replace("\"", "")),
                        Double.parseDouble(row[14].replace("\"", ""))
                    );
                    
                    schools.add(school);
                } catch (NumberFormatException e) {
                    System.err.println("Error parsing row " + i + ": " + e.getMessage());
                }
            }
        }
        
        return schools;
    }
}