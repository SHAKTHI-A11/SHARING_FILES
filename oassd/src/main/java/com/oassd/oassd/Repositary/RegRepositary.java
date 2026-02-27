package com.oassd.oassd.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oassd.oassd.Entity.DasRegistration;

public interface RegRepositary extends JpaRepository<DasRegistration, Integer> {

	DasRegistration findByUsername(String username) ;
}
