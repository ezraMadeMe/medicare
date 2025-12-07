package com.medicare.companion.chart.service;

import com.medicare.companion.chart.model.ItemInfo;
import com.medicare.companion.chart.model.MedicationData;

import java.util.*;

public class MedicationService {

    private List<MedicationData> historyIngredient;
    private List<MedicationData> historyBrand;
    private Map<String, ItemInfo> infoIngredient;
    private Map<String, ItemInfo> infoBrand;

    public MedicationService() {
        initializeData();
    }

    private void initializeData() {
        // 1. 주성분 데이터 생성
        historyIngredient = Arrays.asList(
            createData("C1", "2025-01-01", "1월 1일", 0.75, 10.0, null, null, null),
            createData("C2", "2025-01-16", "1월 16일", 0.75, 20.0, 25.0, null, null),
            createData("C3", "2025-02-01", "2월 1일", 0.75, 20.0, 25.0, null, null),
            createData("C4", "2025-02-16", "2월 16일", 0.25, 20.0, 25.0, 1.0, null),
            createData("C5", "2025-03-01", "3월 1일", 0.25, 20.0, 25.0, 1.0, null),
            createData("C6", "2025-03-16", "3월 16일", 0.25, 10.0, 25.0, 1.0, 250.0)
        );

        // 2. 주성분 메타정보
        infoIngredient = new LinkedHashMap<>();
        infoIngredient.put("alprazolam", new ItemInfo("alprazolam", "Alprazolam", "알프라졸람", 0.75, "#ef4444", "mg", "벤조디아제핀계"));
        infoIngredient.put("escitalopram", new ItemInfo("escitalopram", "Escitalopram", "에스시탈로프람", 20, "#8b5cf6", "mg", "SSRI 항우울제"));
        infoIngredient.put("quetiapine", new ItemInfo("quetiapine", "Quetiapine", "쿠에타핀", 25, "#10b981", "mg", "비정형 항정신병약"));
        infoIngredient.put("clonazepam", new ItemInfo("clonazepam", "Clonazepam", "클로나제팜", 1, "#3b82f6", "mg", "벤조디아제핀계"));
        infoIngredient.put("valproate", new ItemInfo("valproate", "Valproate", "발프로에이트", 250, "#ec4899", "mg", "기분안정제"));

        // 3. 브랜드 데이터 (매핑 예시)
        historyBrand = new ArrayList<>();
        for(MedicationData d : historyIngredient) {
            MedicationData bd = new MedicationData(d.getCycle(), d.getDate(), d.getPeriod());
            bd.addValue("알프람", d.getValues().get("alprazolam"));
            bd.addValue("제프람", d.getValues().get("escitalopram"));
            bd.addValue("환인쿠에타핀", d.getValues().get("quetiapine"));
            bd.addValue("리보트릴", d.getValues().get("clonazepam"));
            bd.addValue("데파코트", d.getValues().get("valproate"));
            historyBrand.add(bd);
        }

        infoBrand = new LinkedHashMap<>();
        infoBrand.put("알프람", new ItemInfo("알프람", "alprazolam", "알프람", 0.75, "#ef4444", "mg", "벤조디아제핀계"));
        infoBrand.put("제프람", new ItemInfo("제프람", "escitalopram", "제프람", 20, "#8b5cf6", "mg", "SSRI 항우울제"));
        infoBrand.put("환인쿠에타핀", new ItemInfo("환인쿠에타핀", "quetiapine", "환인쿠에타핀", 25, "#10b981", "mg", "비정형 항정신병약"));
        infoBrand.put("리보트릴", new ItemInfo("리보트릴", "clonazepam", "리보트릴", 1, "#3b82f6", "mg", "벤조디아제핀계"));
        infoBrand.put("데파코트", new ItemInfo("데파코트", "valproate", "데파코트", 250, "#ec4899", "mg", "기분안정제"));
    }

    private MedicationData createData(String cycle, String date, String period, Double... values) {
        MedicationData data = new MedicationData(cycle, date, period);
        String[] keys = {"alprazolam", "escitalopram", "quetiapine", "clonazepam", "valproate"};
        for (int i = 0; i < values.length; i++) {
            data.addValue(keys[i], values[i]);
        }
        return data;
    }

    public List<MedicationData> getHistory(boolean isIngredient) {
        return isIngredient ? historyIngredient : historyBrand;
    }

    public Map<String, ItemInfo> getInfoMap(boolean isIngredient) {
        return isIngredient ? infoIngredient : infoBrand;
    }
}