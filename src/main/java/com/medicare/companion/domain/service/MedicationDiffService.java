package com.medicare.companion.domain.service;

import com.medicare.companion.domain.dto.Medication;
import com.medicare.companion.domain.dto.MedicationChangeDto; // 아래에 정의
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class MedicationDiffService {

    /**
     * 두 약물 리스트(이전 vs 현재)를 비교하여 변경 사항을 반환합니다.
     */
    public MedicationChangeDto comparePrescriptions(List<Medication> prevList, List<Medication> currList) {
        MedicationChangeDto summary = new MedicationChangeDto();

        // 비교를 쉽게 하기 위해 Map으로 변환 (Key: 약물 ID)
        Map<String, Medication> prevMap = prevList.stream()
                .collect(Collectors.toMap(Medication::getId, Function.identity()));
        
        Map<String, Medication> currMap = currList.stream()
                .collect(Collectors.toMap(Medication::getId, Function.identity()));

        // 1. 신규 추가 (Current에는 있는데 Prev에는 없는 키)
        for (String id : currMap.keySet()) {
            if (!prevMap.containsKey(id)) {
                Medication m = currMap.get(id);
                // 화면에 보여줄 문자열 생성
                summary.getAdded().add(m.getName() + " " + m.getDosage() + "정");
            }
        }

        // 2. 중단 (Prev에는 있는데 Current에는 없는 키)
        for (String id : prevMap.keySet()) {
            if (!currMap.containsKey(id)) {
                Medication m = prevMap.get(id);
                summary.getStopped().add(m.getName());
            }
        }

        // 3. 용량 변경 (둘 다 있는데 dosage가 다른 경우)
        for (String id : currMap.keySet()) {
            if (prevMap.containsKey(id)) {
                Medication curr = currMap.get(id);
                Medication prev = prevMap.get(id);

                // BigDecimal 비교 (compareTo != 0 이면 다름)
                if (curr.getDosage().compareTo(prev.getDosage()) != 0) {
                    String changeType = curr.getDosage().compareTo(prev.getDosage()) > 0 ? "증량" : "감량";
                    
                    String msg = String.format("%s (%s -> %s %s)", 
                        curr.getName(), 
                        prev.getDosage(), 
                        curr.getDosage(), 
                        changeType
                    );
                    summary.getIncreased().add(msg); // 편의상 increased 리스트에 증/감 모두 넣거나 분리 가능
                }
            }
        }

        return summary;
    }
}