package com.my.mycafe_back.api;

import com.my.mycafe_back.dto.DocumentDto;
import com.my.mycafe_back.dto.KakaoApiResponseDto;
import com.my.mycafe_back.dto.OutputDto;
import com.my.mycafe_back.service.CafeService;
import com.my.mycafe_back.service.KakaoAddressSearchService;
import com.my.mycafe_back.service.KakaoCategorySearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// @Controller + @ResponseBody : HTTP 응답 본문(JSON)으로 직렬화돼서 React로 넘어감
// 프론트엔드와 통신하는 REST API(JSON)에 사용
@RestController
@RequiredArgsConstructor
@Slf4j
public class CafeApiController {
    private final KakaoAddressSearchService kakaoAddressSearchService;
    private final KakaoCategorySearchService kakaoCategorySearchService;
    private final CafeService cafeService;

    @GetMapping("/api/cafes")
    public List<OutputDto> search(@RequestParam String address){
        // 1. 주소 검색 API 호출
        KakaoApiResponseDto addressResult = kakaoAddressSearchService.requestAddressSearch(address);
        // 2. 주소를 입력하지 않았거나(null), 검색 실패했을 경우(비어서 옴)
        if(addressResult == null || addressResult.getDocumentList().isEmpty()){
            log.warn("주소 검색 결과가 없습니다");
            return List.of(); // 빈 리스트
        }
        // 3. 첫 번째 결과(0번 인덱스)에서 위경도 추출
        DocumentDto documentDto = addressResult.getDocumentList().get(0);
        // 위도
        double latitude = documentDto.getLatitude();
        // 경도
        double longitude = documentDto.getLongitude();
        log.info("위도(y) : {}, 경도(x) : {}", latitude, longitude);
        // 4. 카테고리 검색 API 호출
        int radius = 1000;
        KakaoApiResponseDto result = kakaoCategorySearchService
                .resultCategorySearch(latitude, longitude, radius);
        // 출력
        for(DocumentDto cafe : result.getDocumentList()){
            log.info("카페명 : {}, 거리 : {}, 전화번호 : {}", cafe.getPlaceName(), cafe.getDistance(), cafe.getPhone());
        }
        // 얻어온 전체 리스트 저장
        if(!result.getDocumentList().isEmpty()){
            cafeService.saveAll(result.getDocumentList());
        }

        // result 중 3개만 출력용 DTO로 변환
        List<OutputDto> outputDtoList = kakaoCategorySearchService.makeOutputDto(result.getDocumentList());
        // 프론트에 보내기
        return outputDtoList;
    }
}
