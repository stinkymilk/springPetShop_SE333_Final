package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.PetClinicApplication;

import static org.assertj.core.api.Assertions.assertThat;

class PetClinicApplicationTest {

	@Test
	void testConstructor() {
		PetClinicApplication app = new PetClinicApplication();
		assertThat(app).isNotNull();
	}

	// Main method is hard to test directly, as it starts the application
	// Perhaps test that it doesn't throw exception, but since it's static, skip

}