package com.medicare.companion.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class VectorAnalysisService {
    
    // 원래는 DB에서 <-> 연산자로 가져오지만, 자바에서 개념적으로 구현하면 이렇습니다.
    public double calculateChangeMagnitude(List<Double> prevVector, List<Double> currVector) {
        // 유클리드 거리 또는 코사인 유사도를 계산하여 "변화량"을 수치화
        // 변화량이 크다 = 처방이 대폭 수정되었다 = 환자 상태가 불안정하다
        double sum = 0.0;
        for (int i = 0; i < prevVector.size(); i++) {
            sum += Math.pow(prevVector.get(i) - currVector.get(i), 2);
        }
        return Math.sqrt(sum); // 변화량 점수 (0~100)
    }
}