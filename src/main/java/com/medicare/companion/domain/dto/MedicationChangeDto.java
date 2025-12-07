package com.medicare.companion.domain.dto;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class MedicationChangeDto {
    private List<String> added = new ArrayList<>();     // 신규 추가된 약
    private List<String> stopped = new ArrayList<>();   // 중단된 약
    private List<String> increased = new ArrayList<>(); // 용량 변경된 약
}