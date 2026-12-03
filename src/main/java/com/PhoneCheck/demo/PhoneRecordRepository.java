package com.PhoneCheck.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneRecordRepository extends JpaRepository<PhoneRecord, Long> {
}