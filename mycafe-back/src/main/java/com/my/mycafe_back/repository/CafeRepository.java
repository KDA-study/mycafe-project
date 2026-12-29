package com.my.mycafe_back.repository;

import com.my.mycafe_back.entity.CafeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CafeRepository extends JpaRepository<CafeEntity, Long> {
    // 쿼리 메서드 (placeId가 중복됐는지 확인)
    boolean existsByPlaceId(String placeId);
}
