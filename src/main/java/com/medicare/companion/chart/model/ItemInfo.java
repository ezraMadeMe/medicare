package com.medicare.companion.chart.model;

public class ItemInfo {
    private String key;
    private String name;
    private String koreanName;
    private double maxDose;
    private String colorHex;
    private String unit;
    private String category;

    public ItemInfo(String key, String name, String koreanName, double maxDose, String colorHex, String unit, String category) {
        this.key = key;
        this.name = name;
        this.koreanName = koreanName;
        this.maxDose = maxDose;
        this.colorHex = colorHex;
        this.unit = unit;
        this.category = category;
    }

    // Getters
    public String getKey() { return key; }
    public String getKoreanName() { return koreanName; }
    public double getMaxDose() { return maxDose; }
    public String getColorHex() { return colorHex; }
    public String getUnit() { return unit; }
    public String getCategory() { return category; }
}