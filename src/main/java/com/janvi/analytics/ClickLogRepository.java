package com.janvi.analytics;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ClickLogRepository extends JpaRepository<ClickLog, Long> {

    long countByShortCode(String shortCode);

    @Query("SELECT c.device, COUNT(c) FROM ClickLog c " +
            "WHERE c.shortCode = :code GROUP BY c.device")
    List<Object[]> clicksPerDevice(@Param("code") String code);
}