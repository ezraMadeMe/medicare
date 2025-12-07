package com.medicare.companion.chart.controller;

import com.medicare.companion.chart.model.ItemInfo;
import com.medicare.companion.chart.model.MedicationData;
import com.medicare.companion.chart.service.MedicationService;
import com.medicare.companion.chart.view.ClinicalChartView;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.*;

public class ClinicalChartController {

    private final ClinicalChartView view;
    private final MedicationService service;
    
    private boolean isIngredientView = true;
    private final Map<String, BooleanProperty> visibilityMap = new HashMap<>();

    public ClinicalChartController(ClinicalChartView view) {
        this.view = view;
        this.service = new MedicationService();
        
        attachEventHandlers();
        refreshData();
    }

    private void attachEventHandlers() {
        // Toggle Buttons
        view.getBtnIngredient().setOnAction(e -> {
            isIngredientView = true;
            view.updateToggleStyle(view.getBtnIngredient(), true);
            view.updateToggleStyle(view.getBtnBrand(), false);
            refreshData();
        });

        view.getBtnBrand().setOnAction(e -> {
            isIngredientView = false;
            view.updateToggleStyle(view.getBtnIngredient(), false);
            view.updateToggleStyle(view.getBtnBrand(), true);
            refreshData();
        });

        // Filter Buttons
        view.getBtnAll().setOnAction(e -> toggleAll(true));
        view.getBtnNone().setOnAction(e -> toggleAll(false));
    }

    private void toggleAll(boolean visible) {
        visibilityMap.values().forEach(prop -> prop.set(visible));
    }

    private void refreshData() {
        view.clearChart();
        visibilityMap.clear();

        List<MedicationData> history = service.getHistory(isIngredientView);
        Map<String, ItemInfo> infoMap = service.getInfoMap(isIngredientView);

        // 1. Setup Visibility Properties
        for (String key : infoMap.keySet()) {
            BooleanProperty prop = new SimpleBooleanProperty(true);
            visibilityMap.put(key, prop);
            
            // Listener: Chart update on checkbox toggle
            prop.addListener((obs, old, isVisible) -> {
                if (isVisible) addSeriesToView(key, infoMap.get(key), history);
                else view.removeChartSeries(key);
            });
            
            // Initial Add
            addSeriesToView(key, infoMap.get(key), history);
        }

        // 2. Update View Components
        view.updateLegend(infoMap, visibilityMap);
        updateAnalysis(history, infoMap);
    }

    private void addSeriesToView(String key, ItemInfo info, List<MedicationData> history) {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(key);

        for (MedicationData data : history) {
            Double val = data.getValues().get(key);
            if (val != null && val > 0) {
                double percent = (val / info.getMaxDose()) * 100.0;
                XYChart.Data<String, Number> point = new XYChart.Data<>(data.getCycle(), percent);
                
                // Tooltip logic needs Node to be created first, usually done after adding to chart
                // For simplicity here, we add a listener to the node property
                point.nodeProperty().addListener((obs, oldNode, newNode) -> {
                    if (newNode != null) {
                        Tooltip t = new Tooltip(
                            info.getKoreanName() + "\n" +
                            "용량: " + val + info.getUnit() + "\n" +
                            "비율: " + String.format("%.1f", percent) + "%"
                        );
                        Tooltip.install(newNode, t);
                        newNode.setStyle("-fx-background-color: " + info.getColorHex() + ", white;");
                    }
                });
                series.getData().add(point);
            }
        }
        view.addChartSeries(series);
        
        // Line styling (lookup needs to happen after adding)
        Node line = series.getNode();
        if (line != null) {
            line.setStyle("-fx-stroke: " + info.getColorHex() + "; -fx-stroke-width: 3px;");
        }
    }

    private void updateAnalysis(List<MedicationData> history, Map<String, ItemInfo> infoMap) {
        List<Node> analysisRows = new ArrayList<>();
        
        for (int i = 0; i < history.size() - 1; i++) {
            MedicationData current = history.get(i);
            MedicationData next = history.get(i + 1);
            
            VBox cycleBox = new VBox(10);
            cycleBox.setStyle("-fx-border-color: #e5e7eb; -fx-border-radius: 8; -fx-background-radius: 8; -fx-background-color: white;");
            
            // Header
            HBox header = new HBox();
            header.setPadding(new Insets(10));
            header.setStyle("-fx-background-color: #eff6ff; -fx-background-radius: 8 8 0 0;");
            header.setAlignment(Pos.CENTER_LEFT);
            Label title = new Label("C" + (i+1) + " → C" + (i+2) + " (" + current.getDate() + " → " + next.getDate() + ")");
            title.setStyle("-fx-font-weight: bold; -fx-text-fill: #1f2937;");
            header.getChildren().add(title);
            
            // Body
            VBox body = new VBox(5);
            body.setPadding(new Insets(10));
            
            boolean hasChange = false;
            for (String key : infoMap.keySet()) {
                Double v1 = current.getValues().get(key);
                Double v2 = next.getValues().get(key);
                ItemInfo info = infoMap.get(key);
                
                double d1 = (v1 == null) ? 0 : v1;
                double d2 = (v2 == null) ? 0 : v2;
                
                if (d1 == 0 && d2 > 0) {
                    body.getChildren().add(createChangeRow("NEW", "신규", info.getKoreanName(), d2 + info.getUnit(), "blue"));
                    hasChange = true;
                } else if (d1 > 0 && d2 == 0) {
                    body.getChildren().add(createChangeRow("STOP", "중단", info.getKoreanName(), "중단", "red"));
                    hasChange = true;
                } else if (d1 > 0 && d2 > 0 && !Objects.equals(d1, d2)) {
                    if (d2 > d1) {
                        double pct = ((d2 - d1) / d1) * 100;
                        body.getChildren().add(createChangeRow("UP", "증량 (+" + Math.round(pct) + "%)", info.getKoreanName(), d1 + " → " + d2, "green"));
                    } else {
                        double pct = ((d1 - d2) / d1) * 100;
                        body.getChildren().add(createChangeRow("DOWN", "감량 (-" + Math.round(pct) + "%)", info.getKoreanName(), d1 + " → " + d2, "orange"));
                    }
                    hasChange = true;
                }
            }
            if(!hasChange) {
                Label l = new Label("변화 없음");
                l.setStyle("-fx-text-fill: #9ca3af; -fx-font-style: italic;");
                body.getChildren().add(l);
            }
            
            cycleBox.getChildren().addAll(header, body);
            analysisRows.add(cycleBox);
        }
        view.updateAnalysisContainer(analysisRows);
    }
    
    // Simple helper for Analysis UI row (could be in View, but logic-heavy)
    private HBox createChangeRow(String type, String typeLabel, String name, String desc, String colorTheme) {
        String bg, text;
        switch (colorTheme) {
            case "blue": bg = "#eff6ff"; text = "#1d4ed8"; break;
            case "green": bg = "#f0fdf4"; text = "#15803d"; break;
            case "orange": bg = "#fff7ed"; text = "#c2410c"; break;
            case "red": bg = "#fef2f2"; text = "#b91c1c"; break;
            default: bg = "#f3f4f6"; text = "#374151";
        }

        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(8));
        row.setStyle("-fx-background-color: " + bg + "; -fx-background-radius: 6;");

        Label lblType = new Label(typeLabel);
        lblType.setMinWidth(60);
        lblType.setStyle("-fx-font-weight: bold; -fx-text-fill: " + text + ";");

        Label lblName = new Label(name);
        lblName.setStyle("-fx-font-weight: bold; -fx-text-fill: #374151;");
        
        Label lblDesc = new Label(desc);
        lblDesc.setStyle("-fx-text-fill: #4b5563;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        row.getChildren().addAll(lblType, lblName, spacer, lblDesc);
        return row;
    }
}