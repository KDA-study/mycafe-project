package com.my.mycafe_back.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class OutputDto {
    private String placeName;
    private String addressName;
    private String phone;
    private double longitude;
    private double latitude;
    private String distance;
    // 길안내 url
    private String directionURL;
    // 로드뷰 url
    private String roadViewURL;
}
