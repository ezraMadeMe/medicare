package com.medicare.companion.chart.model;

import java.util.HashMap;
import java.util.Map;

public class MedicationData {
    private String cycle;
    private String date;
    private String period;
    private Map<String, Double> values = new HashMap<>();

    public MedicationData(String cycle, String date, String period) {
        this.cycle = cycle;
        this.date = date;
        this.period = period;
    }

    public String getCycle() { return cycle; }
    public String getDate() { return date; }
    public String getPeriod() { return period; }
    public Map<String, Double> getValues() { return values; }
    
    public void addValue(String key, Double value) {
        values.put(key, value);
    }
}