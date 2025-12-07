package com.medicare.companion.chart.view;

import com.medicare.companion.chart.model.ItemInfo;
import javafx.beans.property.BooleanProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.Map;

public class ClinicalChartView extends ScrollPane {

    private LineChart<String, Number> lineChart;
    private VBox legendBox;
    private VBox analysisContainer;
    private ToggleButton btnIngredient;
    private ToggleButton btnBrand;
    private Button btnAll;
    private Button btnNone;

    public ClinicalChartView() {
        initUI();
    }

    private void initUI() {
        this.setFitToWidth(true);
        this.setStyle("-fx-background: #f0f9ff; -fx-border-color: transparent;");

        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom right, #eff6ff, #e0e7ff);");

        // 1. Header
        mainLayout.getChildren().add(createHeader());

        // 2. Chart Section
        VBox chartCard = createCard();
        chartCard.getChildren().addAll(createChartHeader(), createChart(), new Separator(), createFilterControls(), createLegendBox());
        mainLayout.getChildren().add(chartCard);

        // 3. Analysis Section
        VBox analysisCard = createCard();
        Label analysisTitle = new Label("⚠️ 주기별 변화 분석");
        analysisTitle.setFont(Font.font("System", FontWeight.BOLD, 18));
        analysisContainer = new VBox(15);
        analysisCard.getChildren().addAll(analysisTitle, new Separator(), analysisContainer);
        mainLayout.getChildren().add(analysisCard);

        this.setContent(mainLayout);
    }

    // --- Component Creation ---

    private VBox createHeader() {
        VBox headerCard = createCard();
        Label title = new Label("정신과 약물 치료 경과 분석");
        title.setFont(Font.font("System", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#1f2937"));
        
        HBox summaryBox = new HBox(15);
        summaryBox.setPadding(new Insets(15, 0, 0, 0));
        summaryBox.getChildren().addAll(
            createSummaryBox("진단", "#eff6ff", "#1e40af", "주요우울장애", "범불안장애"),
            createSummaryBox("치료 목표", "#f0fdf4", "#166534", "불안 증상 완화", "우울 기분 개선"),
            createSummaryBox("치료 경과", "#faf5ff", "#6b21a8", "기간: 3개월", "약물 조정 빈번")
        );
        HBox.setHgrow(summaryBox, Priority.ALWAYS);
        headerCard.getChildren().addAll(title, summaryBox);
        return headerCard;
    }

    private HBox createChartHeader() {
        HBox chartHeader = new HBox();
        chartHeader.setAlignment(Pos.CENTER_LEFT);
        
        Label chartTitle = new Label("약물 변화 추이");
        chartTitle.setFont(Font.font("System", FontWeight.BOLD, 22));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox toggleGroup = new HBox(5);
        toggleGroup.setStyle("-fx-background-color: #f3f4f6; -fx-background-radius: 8; -fx-padding: 4;");
        
        btnIngredient = createStyledToggleButton("주성분", true);
        btnBrand = createStyledToggleButton("약물명", false);
        ToggleGroup viewGroup = new ToggleGroup();
        btnIngredient.setToggleGroup(viewGroup);
        btnBrand.setToggleGroup(viewGroup);
        
        toggleGroup.getChildren().addAll(btnIngredient, btnBrand);
        chartHeader.getChildren().addAll(chartTitle, spacer, toggleGroup);
        return chartHeader;
    }

    private Node createChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Cycle");
        NumberAxis yAxis = new NumberAxis(0, 110, 25);
        yAxis.setLabel("상대적 용량 (%)");

        lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setAnimated(false);
        lineChart.setCreateSymbols(true);
        lineChart.setMinHeight(400);
        return lineChart;
    }

    private Node createFilterControls() {
        HBox filterHeader = new HBox(10);
        filterHeader.setAlignment(Pos.CENTER_LEFT);
        Label filterLabel = new Label("표시할 항목 선택");
        filterLabel.setStyle("-fx-font-weight: bold;");
        
        btnAll = new Button("전체 선택");
        styleMiniButton(btnAll, "#dcfce7", "#15803d");
        btnNone = new Button("전체 해제");
        styleMiniButton(btnNone, "#fee2e2", "#b91c1c");

        filterHeader.getChildren().addAll(filterLabel, new Region(), btnAll, btnNone);
        HBox.setHgrow(filterHeader.getChildren().get(1), Priority.ALWAYS);
        return filterHeader;
    }

    private Node createLegendBox() {
        legendBox = new VBox(10);
        return legendBox;
    }

    // --- Public Methods for Controller ---

    public ToggleButton getBtnIngredient() { return btnIngredient; }
    public ToggleButton getBtnBrand() { return btnBrand; }
    public Button getBtnAll() { return btnAll; }
    public Button getBtnNone() { return btnNone; }
    public LineChart<String, Number> getChart() { return lineChart; }
    
    public void clearChart() { lineChart.getData().clear(); }
    public void addChartSeries(XYChart.Series<String, Number> series) { lineChart.getData().add(series); }
    public void removeChartSeries(String name) { lineChart.getData().removeIf(s -> s.getName().equals(name)); }

    public void updateLegend(Map<String, ItemInfo> infoMap, Map<String, BooleanProperty> visibilityMap) {
        legendBox.getChildren().clear();
        FlowPane legendGrid = new FlowPane(10, 10);
        
        for (Map.Entry<String, ItemInfo> entry : infoMap.entrySet()) {
            String key = entry.getKey();
            ItemInfo info = entry.getValue();
            BooleanProperty visibleProp = visibilityMap.get(key);

            HBox itemBox = new HBox(8);
            itemBox.setAlignment(Pos.CENTER_LEFT);
            itemBox.setPadding(new Insets(8));
            itemBox.setPrefWidth(200);
            
            CheckBox cb = new CheckBox();
            cb.selectedProperty().bindBidirectional(visibleProp);
            
            Label nameLabel = new Label(info.getKoreanName());
            nameLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #374151;");
            
            Label catLabel = new Label(info.getCategory());
            catLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: #6b7280;");
            
            VBox textBox = new VBox(0, nameLabel, catLabel);
            itemBox.getChildren().addAll(cb, textBox);
            
            // Style logic
            visibleProp.addListener((obs, o, n) -> updateLegendStyle(itemBox, n, info.getColorHex()));
            updateLegendStyle(itemBox, visibleProp.get(), info.getColorHex());

            itemBox.setOnMouseClicked(e -> {
                 if(e.getTarget() != cb && e.getTarget() != cb.lookup(".box")) cb.setSelected(!cb.isSelected());
            });
            legendGrid.getChildren().add(itemBox);
        }
        legendBox.getChildren().add(legendGrid);
    }
    
    public void updateAnalysisContainer(java.util.List<Node> rows) {
        analysisContainer.getChildren().setAll(rows);
    }

    // --- Styling Helpers ---
    private VBox createCard() {
        VBox card = new VBox(15);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        return card;
    }

    private VBox createSummaryBox(String title, String bg, String text, String... items) {
        VBox box = new VBox(5);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: " + bg + "; -fx-background-radius: 10;");
        Label t = new Label(title);
        t.setStyle("-fx-font-weight: bold; -fx-text-fill: " + text + ";");
        box.getChildren().add(t);
        for(String s : items) {
            Label i = new Label("• " + s);
            i.setStyle("-fx-text-fill: " + text + "; -fx-font-size: 12px;");
            box.getChildren().add(i);
        }
        return box;
    }

    private ToggleButton createStyledToggleButton(String text, boolean initial) {
        ToggleButton btn = new ToggleButton(text);
        btn.setPrefWidth(80);
        updateToggleStyle(btn, initial);
        return btn;
    }

    public void updateToggleStyle(ToggleButton btn, boolean active) {
        if (active) {
            btn.setStyle("-fx-background-color: white; -fx-text-fill: #2563eb; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 2,0,0,1);");
        } else {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #4b5563;");
        }
    }

    private void styleMiniButton(Button btn, String bg, String text) {
        btn.setStyle("-fx-background-color: " + bg + "; -fx-text-fill: " + text + "; -fx-font-size: 11px; -fx-background-radius: 4; -fx-cursor: hand;");
    }

    private void updateLegendStyle(HBox box, boolean active, String color) {
        String border = active ? color : "#e5e7eb";
        String bg = active ? "white" : "#f9fafb";
        box.setStyle("-fx-border-color: " + border + "; -fx-border-width: 2; -fx-background-color: " + bg + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-cursor: hand;");
    }
}