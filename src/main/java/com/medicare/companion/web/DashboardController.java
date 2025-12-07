package com.medicare.companion.web;

import com.medicare.companion.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // 화면을 리턴하는 컨트롤러
@RequiredArgsConstructor
public class DashboardController {

    private final UserRepository userRepository;

    @GetMapping("/") // 메인 페이지 접속 시 실행
    public String dashboard(Model model) {
        // 1. DB에서 모든 환자 정보 가져오기
        var users = userRepository.findAll();
        
        // 2. HTML에 'users'라는 이름으로 데이터 전달
        model.addAttribute("users", users);
        
        // 3. templates/dashboard.html 파일을 보여줘라
        return "dashboard"; 
    }
}