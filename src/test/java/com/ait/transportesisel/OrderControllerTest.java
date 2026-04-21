package com.ait.transportesisel;

import com.ait.transportesisel.controller.OrderController;
import com.ait.transportesisel.model.Order;
import com.ait.transportesisel.model.Status;
import com.ait.transportesisel.repository.DriverRepository;
import com.ait.transportesisel.repository.OrderRepository;
import com.ait.transportesisel.security.JwtFilter;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = OrderController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = JwtFilter.class))
@AutoConfigureMockMvc(addFilters = false)
public class OrderControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private OrderRepository orderRepository;
	
	@MockBean
	private DriverRepository driverRepository;

	@Test
	void testGetOrderById() throws Exception {
		UUID id = UUID.randomUUID();
		Order order = new Order();
		order.setId(id);
		order.setOrigin("CDMX");
		order.setDestination("Guadalajara");
		order.setStatus(Status.CREATED);
		order.setCreatedAt(LocalDateTime.now());
		order.setUpdatedAt(LocalDateTime.now());

		Mockito.when(orderRepository.findById(id)).thenReturn(Optional.of(order));

		mockMvc.perform(get("/orders/" + id)).andExpect(status().isOk());
	}
}
