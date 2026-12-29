package com.my.mycafe_back.service;

import com.my.mycafe_back.dto.DocumentDto;
import com.my.mycafe_back.repository.CafeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CafeService {
    private final CafeRepository cafeRepository;

    // documentList를 받아서 DB에 저장
    public void saveAll(List<DocumentDto> documentList) {
        for(DocumentDto dto : documentList){
            // 이미 DB에 있는 카페는 건너뛰고 새 카페만 저장
            boolean exists = cafeRepository.existsByPlaceId(dto.getPlaceId());
            if(exists) {
                continue;
            }
            cafeRepository.save(DocumentDto.toEntity(dto));
        }
    }

}
