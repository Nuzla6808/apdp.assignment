/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package data.supermarket;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 *
 * @author Fathima
 */
class ProductAnalyzer {

    static List<Map.Entry<String, Integer>> getTopSellingProducts(File file) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
              Map<String, Integer> sales = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String product = parts[1].trim();
                    int qty = Integer.parseInt(parts[2].trim());
                    sales.put(product, sales.getOrDefault(product, 0) + qty);
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }

        return sales.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(5)
                .collect(Collectors.toList());
    }
        
    }
    

