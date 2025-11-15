/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package data.supermarket;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Fathima
 */
class metricsMap {

    static Iterable<Map.Entry<String, ProductMetrics>> entrySet() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.

        Map<String, ProductMetrics> metricsMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("sales_data.csv"))) {
            String line = reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(",");
                String b = tokens[0]; // Branch
                String product = tokens[1];
                int quantity = Integer.parseInt(tokens[2]);
                double price = Double.parseDouble(tokens[3]);
                Object branch = null;

                if (b.equals(branch)) {
                    ProductMetrics m = metricsMap.getOrDefault(product, new ProductMetrics());
                    m.totalTransactions++;
                    m.totalQuantity += quantity;
                    m.totalRevenue += quantity * price;
                    metricsMap.put(product, m);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return (Iterable<Map.Entry<String, ProductMetrics>>) metricsMap;
    }



    }
    

