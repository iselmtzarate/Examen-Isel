package com.ait.transportesisel;

import com.ait.transportesisel.controller.DriverController;
import com.ait.transportesisel.model.Driver;
import com.ait.transportesisel.repository.DriverRepository;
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

import java.util.Optional;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = DriverController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = JwtFilter.class))
@AutoConfigureMockMvc(addFilters = false)
public class DriverControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private DriverRepository driverRepository;

	@Test
	void testGetDriverById() throws Exception {
		UUID id = UUID.randomUUID();
		Driver driver = new Driver();
		driver.setId(id);
		driver.setName("Isel Martínez Zárate");
		driver.setLicenseNumber("ABC123");
		driver.setActive(true);

		Mockito.when(driverRepository.findById(id)).thenReturn(Optional.of(driver));

		mockMvc.perform(get("/drivers/" + id)).andExpect(status().isOk());
	}
}
