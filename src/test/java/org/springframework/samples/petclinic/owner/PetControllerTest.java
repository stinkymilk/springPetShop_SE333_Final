package org.springframework.samples.petclinic.owner;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

/**
 * Test class for {@link PetController}
 *
 * @author Colin But
 */
@SpringBootTest
class PetControllerTest {

	@Autowired
	private WebApplicationContext context;

	private MockMvc mockMvc;

	@BeforeEach
	void setup() {
		mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
	}

	@Test
	void testInitCreationForm() throws Exception {
		mockMvc.perform(get("/owners/1/pets/new"))
			.andExpect(status().isOk())
			.andExpect(model().attributeExists("pet"))
			.andExpect(view().name("pets/createOrUpdatePetForm"));
	}

	@Test
	void testInitUpdateForm() throws Exception {
		mockMvc.perform(get("/owners/1/pets/1/edit"))
			.andExpect(status().isOk())
			.andExpect(model().attributeExists("pet"))
			.andExpect(view().name("pets/createOrUpdatePetForm"));
	}

	@Test
	void testProcessCreationFormSuccess() throws Exception {
		mockMvc.perform(
				post("/owners/1/pets/new").param("name", "Buddy").param("birthDate", "2020-01-01").param("type", "dog"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/owners/1"));
	}

	@Test
	void testProcessCreationFormDuplicateName() throws Exception {
		mockMvc.perform(post("/owners/1/pets/new").param("name", "Leo") // assuming Leo
																		// exists
			.param("birthDate", "2020-01-01")
			.param("type", "cat"))
			.andExpect(status().isOk())
			.andExpect(model().attributeHasFieldErrors("pet", "name"))
			.andExpect(view().name("pets/createOrUpdatePetForm"));
	}

	@Test
	void testProcessCreationFormFutureBirthDate() throws Exception {
		mockMvc
			.perform(post("/owners/1/pets/new").param("name", "FuturePet")
				.param("birthDate", "2030-01-01")
				.param("type", "dog"))
			.andExpect(status().isOk())
			.andExpect(model().attributeHasFieldErrors("pet", "birthDate"))
			.andExpect(view().name("pets/createOrUpdatePetForm"));
	}

	@Test
	void testProcessUpdateFormSuccess() throws Exception {
		mockMvc
			.perform(post("/owners/1/pets/1/edit").param("name", "UpdatedLeo")
				.param("birthDate", "2020-01-01")
				.param("type", "cat"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/owners/1"));
	}

	@Test
	void testProcessUpdateFormDuplicateName() throws Exception {
		mockMvc.perform(post("/owners/1/pets/1/edit")
				.param("name", "Basil")  // assuming Basil exists for owner 1
				.param("birthDate", "2020-01-01")
				.param("type", "hamster"))
			.andExpect(status().isOk())
			.andExpect(model().attributeHasFieldErrors("pet", "name"))
			.andExpect(view().name("pets/createOrUpdatePetForm"));
	}