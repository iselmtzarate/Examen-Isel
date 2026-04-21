package com.ait.transportesisel.repository;

import com.ait.transportesisel.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DriverRepository extends JpaRepository<Driver, UUID> {
	List<Driver> findByActiveTrue();
}
