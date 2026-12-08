package com.voltlog.repository;

import com.voltlog.model.ChargeSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChargeSessionRepository extends JpaRepository<ChargeSession, Long> {
    List<ChargeSession> findAllByOrderByDateDesc();
}
