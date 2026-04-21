package com.ait.transportesisel.controller;

import com.ait.transportesisel.model.Driver;
import com.ait.transportesisel.repository.DriverRepository;
import jakarta.validation.Valid;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/drivers")
public class DriverController {

	private static final Logger log = LogManager.getLogger(DriverController.class);

	private final DriverRepository driverRepository;

	public DriverController(DriverRepository driverRepository) {
		this.driverRepository = driverRepository;
	}

	// GET: obtiene todos los conductores
	@GetMapping
	public List<Driver> getAllDrivers() {
		log.info("Consultando todos los conductores");
		return driverRepository.findAll();
	}

	// GET: obtiene un conductor por id
	@GetMapping("/{id}")
	public ResponseEntity<Driver> getDriverById(@PathVariable UUID id) {
		log.info("Consultando conductor con id {}", id);
		return driverRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// POST: crea un nuevo conductor
	@PostMapping
	public ResponseEntity<Driver> createDriver(@Valid @RequestBody Driver driver) {
		log.info("Creando nuevo conductor {}", driver.getName());
		Driver saved = driverRepository.save(driver);
		return ResponseEntity.ok(saved);
	}

	// POST bulk: crear varios conductores
	@PostMapping("/bulk")
	public List<Driver> createDrivers(@Valid @RequestBody List<Driver> drivers) {
        log.info("Creando varios conductores");
		return driverRepository.saveAll(drivers);
	}

	// PUT: actualiza un conductor existente
	@PutMapping("/{id}")
	public ResponseEntity<Driver> updateDriver(@PathVariable UUID id, @Valid @RequestBody Driver driverDetails) {
		log.info("Actualizando conductor con id {}", id);
		return driverRepository.findById(id).map(driver -> {
			driver.setName(driverDetails.getName());
			driver.setLicenseNumber(driverDetails.getLicenseNumber());
			driver.setActive(driverDetails.isActive());
			Driver updated = driverRepository.save(driver);
			return ResponseEntity.ok(updated);
		}).orElse(ResponseEntity.notFound().build());
	}

	// PUT bulk: actualiza a varios conductores
	@PutMapping("/bulk")
	public List<Driver> updateDrivers(@Valid @RequestBody List<Driver> drivers) {
        log.info("Actualizando varios conductores");
		return driverRepository.saveAll(drivers);
	}

	// DELETE: elimina un conductor
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDriver(@PathVariable UUID id) {
		log.info("Eliminando conductor con id {}", id);
		return driverRepository.findById(id).map(driver -> {
			driverRepository.delete(driver);
			return ResponseEntity.noContent().<Void>build();
		}).orElse(ResponseEntity.notFound().build());
	}

	// DELETE bulk: eliminar varios drivers
	@DeleteMapping("/delete")
	public ResponseEntity<Void> deleteDrivers(@RequestBody List<UUID> ids) {
		log.info("Eliminando varios conductores");
		ids.forEach(driverRepository::deleteById);
		return ResponseEntity.noContent().build();
	}

	// GET: lista solo conductores activos
	@GetMapping("/active")
	public List<Driver> getActiveDrivers() {
		log.info("Consultando conductores activos");
		return driverRepository.findByActiveTrue();
	}
}
