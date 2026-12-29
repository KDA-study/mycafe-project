package com.my.mycafe_back.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.my.mycafe_back.entity.CafeEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DocumentDto {
    @JsonProperty("id")
    private String placeId;
    @JsonProperty("place_name")
    private String placeName;
    @JsonProperty("address_name")
    private String addressName;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("x")
    private double longitude;
    @JsonProperty("y")
    private double latitude;
    @JsonProperty("distance")
    private double distance;

    // DTO -> Entity
    public static CafeEntity toEntity(DocumentDto dto){
        return CafeEntity.builder()
                .placeId(dto.getPlaceId())
                .placeName(dto.getPlaceName())
                .addressName(dto.getAddressName())
                .phone(dto.getPhone())
                .latitude(dto.getLatitude())
                .longitude(dto.getLongitude())
                .build();
    }
}
