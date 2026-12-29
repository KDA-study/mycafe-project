package com.my.mycafe_back.service;

import com.my.mycafe_back.dto.KakaoApiResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.RestClient;

@Service
@Slf4j
@RequiredArgsConstructor
public class KakaoAddressSearchService {
    private final RestClient restClient;

    // 카카오 REST API Key 환경변수에서 가져오기
    @Value("${kakao.rest.api.key}")
    private  String kakaoRestApiKey;
    // 주소로 위경도 찾기 URL
    private static final String KAKAO_ADDRESS_URL = "https://dapi.kakao.com/v2/local/search/address";

    // 주소로 위경도 찾는 서비스
    public KakaoApiResponseDto requestAddressSearch(String address){
        if (ObjectUtils.isEmpty(address)) {
            return null;
        }
        // 쿼리 생성하기
        // https://dapi.kakao.com/v2/local/search/address?query=경기 수원시 팔달구 중부대로 100
        String url = KAKAO_ADDRESS_URL + "?query={query}";
        KakaoApiResponseDto response = restClient.get()
                .uri(url, address)
                .header(HttpHeaders.AUTHORIZATION, "KakaoAK " + kakaoRestApiKey)
                // 실제 HTTP GET 요청을 보내고 응답을 받음
                .retrieve()
                // 응답 JSON을 DTO 객체로
                .body(KakaoApiResponseDto.class);
        log.info("주소 검색 결과 : {}", response);
        return response;
    }
}
