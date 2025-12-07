package com.medicare.companion.web;

import com.medicare.companion.domain.dto.PrescriptionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/doctor/prescription")
public class PrescriptionController {

    @GetMapping("/new")
    public String newPrescriptionForm(Model model) {
        // 빈 폼 객체 전달
        PrescriptionForm form = new PrescriptionForm();
        // 기본으로 약물 입력칸 1개는 보여주기 위함
        form.getMedications().add(new PrescriptionForm.MedicationItem());
        
        model.addAttribute("form", form);
        
        // 약물 검색용 더미 데이터 (실제로는 DB에서 조회)
        List<DrugOption> drugs = Arrays.asList(
            new DrugOption("MED-001", "알프람정 0.25mg (항불안제)"),
            new DrugOption("MED-002", "알프람정 0.5mg (항불안제)"),
            new DrugOption("MED-003", "제프람정 10mg (항우울제)"),
            new DrugOption("MED-008", "졸피드정 10mg (수면제)")
        );
        model.addAttribute("drugOptions", drugs);
        
        return "prescription-form";
    }

    @PostMapping("/save")
    public String savePrescription(@ModelAttribute PrescriptionForm form) {
        // TODO: Service를 호출하여 환자 생성 -> 처방전 생성 -> 약물/스케줄 생성 (Transaction)
        System.out.println("신규 환자: " + form.getPatientName());
        System.out.println("처방 약물 수: " + form.getMedications().size());
        
        // 저장이 완료되면 대시보드로 이동
        return "redirect:/doctor/dashboard";
    }
    
    // 약물 목록용 단순 DTO
    record DrugOption(String id, String name) {}
}