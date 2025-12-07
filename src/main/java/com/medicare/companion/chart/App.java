package com.medicare.companion.chart;

import com.medicare.companion.chart.controller.ClinicalChartController;
import com.medicare.companion.chart.view.ClinicalChartView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. View 생성
        ClinicalChartView view = new ClinicalChartView();
        
        // 2. Controller 생성 (View 주입)
        new ClinicalChartController(view);
        
        // 3. Stage 설정
        Scene scene = new Scene(view, 1200, 900);
        primaryStage.setTitle("MediCare Companion - MVC Chart");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}