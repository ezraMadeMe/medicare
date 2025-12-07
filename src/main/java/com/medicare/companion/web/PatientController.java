package com.medicare.companion.web;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PatientController {

    @GetMapping("/p/{userId}")
    public String patientView(@PathVariable String userId, Model model) {
        // [가상 데이터] 지난달 vs 이번달 비교 결과
        // 실제로는 DB에서 지난달 처방과 이번달 처방을 조회해서 비교 서비스(DiffService)를 돌려야 합니다.
        
        List<String> added = Arrays.asList("쿠에타핀정 25mg (수면보조)");
        List<String> increased = Arrays.asList("제프람정 10mg → 20mg (증량)");
        List<String> stopped = Arrays.asList("졸피드정 (중단)");

        model.addAttribute("userName", "박복합");
        model.addAttribute("added", added);
        model.addAttribute("increased", increased);
        model.addAttribute("stopped", stopped);
        
        // (기존의 타임라인 데이터도 함께 전달...)
        return "mobile-receipt-v2";
    }
}