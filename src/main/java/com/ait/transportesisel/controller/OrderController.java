package com.ait.transportesisel.controller;

import com.ait.transportesisel.model.Driver;
import com.ait.transportesisel.model.Order;
import com.ait.transportesisel.model.Status;
import com.ait.transportesisel.repository.DriverRepository;
import com.ait.transportesisel.repository.OrderRepository;
import jakarta.validation.Valid;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private static final Logger log = LogManager.getLogger(OrderController.class);
	private final OrderRepository orderRepository;
	private final DriverRepository driverRepository;

	public OrderController(OrderRepository orderRepository, DriverRepository driverRepository) {
		this.orderRepository = orderRepository;
		this.driverRepository = driverRepository;
	}

	// GET: todas las órdenes
	@GetMapping
	public List<Order> getAllOrders() {
		log.info("Consultando todas las ordenes");
		return orderRepository.findAll();
	}

	// GET: orden por id
	@GetMapping("/{id}")
	public ResponseEntity<Order> getOrderById(@PathVariable UUID id) {
		log.info("Consultando conductor con id {}", id);
		return orderRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// POST: crear orden (estado inicial CREATED)
	@PostMapping
	public Order createOrder(@Valid @RequestBody Order order) {
		log.info("Creando nueva orden {}", order.getId());
		order.setStatus(Status.CREATED);
		order.setCreatedAt(LocalDateTime.now());
		order.setUpdatedAt(LocalDateTime.now());
		return orderRepository.save(order);
	}

	// POST bulk: crear varias órdenes
	@PostMapping("/bulk")
	public List<Order> createOrders(@Valid @RequestBody List<Order> orders) {
		log.info("Creando varias ordenes");
		orders.forEach(o -> {
			o.setStatus(Status.CREATED);
			o.setCreatedAt(LocalDateTime.now());
			o.setUpdatedAt(LocalDateTime.now());
		});
		return orderRepository.saveAll(orders);
	}

	// PUT: actualizar orden
	@PutMapping("/{id}")
	public ResponseEntity<Order> updateOrder(@PathVariable UUID id, @Valid @RequestBody Order orderDetails) {
		log.info("Actualizando orden con id {}", id);
		return orderRepository.findById(id).map(order -> {
			order.setStatus(orderDetails.getStatus());
			order.setOrigin(orderDetails.getOrigin());
			order.setDestination(orderDetails.getDestination());
			order.setDriver(orderDetails.getDriver());
			order.setUpdatedAt(LocalDateTime.now());
			Order updated = orderRepository.save(order);
			return ResponseEntity.ok(updated);
		}).orElse(ResponseEntity.notFound().build());
	}

	// PUT bulk: actualizar varias órdenes
	@PutMapping("/bulk")
	public List<Order> updateOrders(@Valid @RequestBody List<Order> orders) {
		log.info("Actualizando varias ordenes");
		orders.forEach(o -> o.setUpdatedAt(LocalDateTime.now()));
		return orderRepository.saveAll(orders);
	}

	// DELETE: eliminar orden
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteOrder(@PathVariable UUID id) {
		log.info("Eliminando una orden con id {}", id);
		return orderRepository.findById(id).map(order -> {
			orderRepository.delete(order);
			return ResponseEntity.noContent().<Void>build();
		}).orElse(ResponseEntity.notFound().build());
	}

	// DELETE bulk: eliminar varias órdenes
	@DeleteMapping("/delete")
	public ResponseEntity<Void> deleteOrders(@RequestBody List<UUID> ids) {
		log.info("Eliminando varias ordenes");
		ids.forEach(orderRepository::deleteById);
		return ResponseEntity.noContent().build();
	}

	// Asignar un conductor a una orden
	@PutMapping("/{orderId}/assign")
	public ResponseEntity<?> assignDriverToOrder(@PathVariable UUID orderId, @RequestBody Map<String, UUID> request) {
		log.info("Asignando conductor a orden {}", orderId);
		try {
			UUID driverId = request.get("driverId");
			Order order = orderRepository.findById(orderId)
					.orElseThrow(() -> new RuntimeException("Orden no encontrada"));
			Driver driver = driverRepository.findById(driverId)
					.orElseThrow(() -> new RuntimeException("Conductor no encontrado"));

			if (!driver.isActive()) {
				log.warn("El conductor {} no está activo", driverId);
				return ResponseEntity.badRequest().body("El conductor no está activo");
			}
			if (!order.getStatus().equals(Status.CREATED)) {
				log.warn("La orden {} no está en estado CREATED", orderId);
				return ResponseEntity.badRequest().body("La orden no está en estado CREATED");
			}

			order.setDriver(driver);
			order.setStatus(Status.ASSIGNED);
			order.setUpdatedAt(LocalDateTime.now());
			log.info("Conductor {} asignado correctamente a orden {}", driverId, orderId);
			return ResponseEntity.ok(orderRepository.save(order));
		} catch (Exception e) {
			log.error("Error en OrderController.assignDriverToOrder() para orden {}: {}", orderId, e.getMessage(), e);
			return ResponseEntity.internalServerError().body("Error interno al asignar conductor");
		}
	}

	// Subir un archivo PDF
	@PostMapping("/{orderId}/assign/pdf")
	public ResponseEntity<String> uploadPdf(@PathVariable UUID orderId, @RequestParam("file") MultipartFile file) {
		log.info("Subiendo archivo PDF para orden {}", orderId);
		if (!"application/pdf".equals(file.getContentType())) {
			log.warn("Archivo inválido para orden {}: {}", orderId, file.getContentType());
			return ResponseEntity.badRequest().body("Solo se permiten archivos PDF");
		}
		log.info("Archivo PDF agregado correctamente a orden {}", orderId);
		return ResponseEntity.ok("Archivo PDF agregado correctamente");
	}

	// Subir una imagen (.png, .jpg)
	@PostMapping("/{orderId}/assign/image")
	public ResponseEntity<String> uploadImage(@PathVariable UUID orderId, @RequestParam("file") MultipartFile file) {
		log.info("Subiendo imagen para orden {}", orderId);
		if (file.getContentType() == null || !file.getContentType().startsWith("image/")) {
			log.warn("Archivo inválido para orden {}: {}", orderId, file.getContentType());
			return ResponseEntity.badRequest().body("Solo se permiten imágenes PNG/JPG");
		}
		log.info("Imagen agregada correctamente a orden {}", orderId);
		return ResponseEntity.ok("Imagen agregada correctamente");
	}
}