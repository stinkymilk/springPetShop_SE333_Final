package org.springframework.samples.petclinic.vet;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SpecialtyTest {

	@Test
	void testConstructor() {
		Specialty specialty = new Specialty();
		assertThat(specialty).isNotNull();
	}

}