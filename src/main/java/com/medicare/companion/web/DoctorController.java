package com.medicare.companion.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.medicare.companion.domain.repository.UserRepository;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController {

    private final UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // 실제로는 DB의 pgvector 연산 결과를 가져옵니다.
        // 여기서는 예시로 하드코딩된 '안정성 점수'를 보여줍니다.
        
        List<PatientStatDto> patients = new ArrayList<>();
        patients.add(new PatientStatDto("박복합", "우울증/공황", 85, "🚨 급격한 변화 (안정성 낮음)"));
        patients.add(new PatientStatDto("이변경", "불면증", 20, "✅ 안정적 유지 중"));
        patients.add(new PatientStatDto("김초기", "우울증", 45, "⚠️ 초기 용량 조절 중"));

        model.addAttribute("patients", patients);
        return "doctor-dashboard";
    }
    
    // DTO 내부 클래스
    @Data @AllArgsConstructor
    static class PatientStatDto {
        private String name;
        private String diagnosis;
        private int vectorDistance; // 벡터 거리 (변화량)
        private String statusMsg;
    }
}