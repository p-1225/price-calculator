package com.example.pricecalculator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class CalculatorController {

    private List<double[]> priceData = new ArrayList<>();

    public CalculatorController() {
        // 初始化所有数据：a, b(固定), c(固定), d, total
        double[][] initialData = {
            {27.58, 4.24, 4.24, 6.36, 42.42},
            {38.87, 5.94, 5.94, 9.23, 59.9},
            {38.42, 5.94, 5.94, 8.78, 59},
            {25.23, 3.83, 3.83, 6.13, 39},
            {25.68, 3.83, 3.83, 6.57, 39.9},
            {32.48, 5.02, 5.02, 7.35, 49.9},
            {43.61, 6.79, 6.79, 9.65, 69},
            {16.31, 2.54, 2.54, 3.7, 25},
            {49.69, 6.79, 6.79, 15.73, 79},
            {19.33, 2.98, 2.98, 4.46, 29.75},
            {22.05, 3.39, 3.39, 5.09, 33.92},
            {32.6, 5.02, 5.02, 7.52, 50.15},
            {16.52, 2.54, 2.54, 3.81, 25.42},
            {13.86, 2.1, 2.1, 3.19, 21.25},
            {11.05, 1.7, 1.7, 2.55, 17},
            {41.44, 6.38, 6.38, 9.56, 63.75},
            {8.29, 1.28, 1.28, 1.91, 12.75},
            {30.39, 4.68, 4.68, 7.01, 46.75},
            {10.99, 1.69, 1.69, 2.54, 16.92},
            {27.58, 4.24, 4.24, 6.36, 42.42},
            {44.2, 6.8, 6.8, 10.2, 68},
            {21.55, 3.32, 3.32, 4.97, 33.15},
            {32.6, 5.02, 5.02, 7.52, 50.15},
            {33.10, 5.09, 5.09, 7.64, 50.92},
            {38.11, 5.87, 5.87, 8.8, 58.65},
            {38.63, 5.94, 5.94, 8.91, 59.42},
            {54.69, 8.42, 8.42, 12.62, 84.15},
            {9.89, 1.52, 1.52, 2.28, 15.22},
            {5.48, 0.84, 0.84, 1.26, 8.42},
            {22.05, 3.39, 3.39, 5.09, 33.92},
            {32.6, 5.02, 5.02, 7.52, 50.15},
            {16.52, 2.54, 2.54, 3.81, 25.42},
            {13.86, 2.1, 2.1, 3.19, 21.25},
            {11.05, 1.7, 1.7, 2.55, 17},
            {41.44, 6.38, 6.38, 9.56, 63.75},
            {8.29, 1.28, 1.28, 1.91, 12.75},
            {10.99, 1.69, 1.69, 2.54, 16.92},
            {27.58, 4.24, 4.24, 6.36, 42.42},
            {44.2, 6.8, 6.8, 10.2, 68},
            {21.55, 3.32, 3.32, 4.97, 33.15},
            {65.75, 10.12, 10.12, 15.17, 101.15},
            {49.17, 7.57, 7.57, 11.35, 75.65},
            {27.07, 4.17, 4.17, 6.25, 41.65},
            {22.05, 3.39, 3.39, 5.09, 33.92},
            {22.05, 3.39, 3.39, 5.09, 33.92},
            {27.07, 4.17, 4.17, 6.25, 41.65},
            {10.99, 1.69, 1.69, 2.54, 16.92},
            {93.37, 14.37, 14.37, 21.55, 143.65},
            {16.52, 2.54, 2.54, 3.81, 25.42},
            {16.52, 2.54, 2.54, 3.81, 25.42},
            {27.58, 4.24, 4.24, 6.36, 42.42},
            {27.58, 4.24, 4.24, 6.36, 42.43},
            {27.58, 4.24, 4.24, 6.36, 42.44},
            {27.58, 4.24, 4.24, 6.36, 42.45},
            {27.58, 4.24, 4.24, 6.36, 42.46},
            {27.58, 4.24, 4.24, 6.36, 42.47},
            {27.58, 4.24, 4.24, 6.36, 42.48},
            {27.58, 4.24, 4.24, 6.36, 42.49},
            {27.58, 4.24, 4.24, 6.36, 42.50},
            {27.58, 4.24, 4.24, 6.36, 42.51},
            {27.58, 4.24, 4.24, 6.36, 42.52},
            {27.58, 4.24, 4.24, 6.36, 42.53},
            {27.58, 4.24, 4.24, 6.36, 42.54},
            {27.58, 4.24, 4.24, 6.36, 42.55},
            {27.58, 4.24, 4.24, 6.36, 42.56},
            {27.58, 4.24, 4.24, 6.36, 42.57},
            {27.58, 4.24, 4.24, 6.36, 42.58},
            {27.58, 4.24, 4.24, 6.36, 42.59},
            {27.58, 4.24, 4.24, 6.36, 42.60},
            {27.58, 4.24, 4.24, 6.36, 42.61},
            {27.58, 4.24, 4.24, 6.36, 42.62},
            {19.34, 2.98, 2.98, 4.46, 29.75},
            {44.15, 6.79, 6.79, 10.19, 67.92},
            {49.67, 7.64, 7.64, 11.46, 76.41},
            {35.91, 5.53, 5.53, 8.29, 55.26},
            {30.39, 4.68, 4.68, 7.01, 46.76},
            {41.44, 6.38, 6.38, 9.56, 63.76},
            {43.65, 6.72, 6.72, 10.07, 67.15},
            {24.86, 3.83, 3.83, 5.74, 38.25},
            {8.79, 1.35, 1.35, 2.03, 13.52}
        };
        
        for (double[] row : initialData) {
            priceData.add(row);
        }
    }

    @GetMapping("/")
    public String calculator() {
        return "calculator";
    }

    @PostMapping("/match")
    @ResponseBody
    public Map<String, Object> matchPrice(@RequestParam double targetPrice) {
        Map<String, Object> response = new HashMap<>();
        
        List<Map<String, Object>> matches = new ArrayList<>();
        
        for (double[] row : priceData) {
            double originalTotal = row[4];
            double diff = Math.abs(originalTotal - targetPrice);
            
            // 只匹配差值在合理范围内的结果（比如差值绝对值小于等于原总价的一半）
            if (diff <= originalTotal * 0.5) {
                Map<String, Object> match = new HashMap<>();
                
                // 根据新总价重新计算第一个和第四个数
                double a = row[0];
                double b = row[1];
                double c = row[2];
                double d = row[3];
                
                double sum = targetPrice - b - c;
                double diffAD = a - d;
                
                double newA = (sum + diffAD) / 2;
                double newD = (sum - diffAD) / 2;
                
                match.put("a", formatNumber(newA));
                match.put("b", formatNumber(b));
                match.put("c", formatNumber(c));
                match.put("d", formatNumber(newD));
                match.put("total", formatNumber(targetPrice));
                match.put("formula", formatNumber(newA) + "+" + formatNumber(b) + "+" + formatNumber(c) + "+" + formatNumber(newD) + "=" + formatNumber(targetPrice) + "元");
                match.put("originalTotal", originalTotal);
                match.put("diff", diff);
                match.put("fixedB", b);
                match.put("fixedC", c);
                
                matches.add(match);
            }
        }
        
        // 按差值排序，差值小的排前面
        matches.sort((m1, m2) -> {
            double d1 = (Double) m1.get("diff");
            double d2 = (Double) m2.get("diff");
            return Double.compare(d1, d2);
        });
        
        // 只返回前10个最佳匹配，并去重（根据fixedB和fixedC）
        List<Map<String, Object>> uniqueMatches = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        
        for (Map<String, Object> match : matches) {
            String key = match.get("fixedB") + "_" + match.get("fixedC");
            if (!seen.contains(key)) {
                seen.add(key);
                uniqueMatches.add(match);
                if (uniqueMatches.size() >= 10) break;
            }
        }
        
        response.put("success", true);
        response.put("matches", uniqueMatches);
        response.put("targetPrice", targetPrice);
        
        return response;
    }
    
    private String formatNumber(double num) {
        if (num == Math.floor(num) && Math.abs(num) < 1e9) {
            return String.valueOf((int) num);
        }
        return String.format("%.2f", num);
    }
}
