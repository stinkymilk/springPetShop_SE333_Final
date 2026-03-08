package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PetTypeTest {

	@Test
	void testConstructor() {
		PetType petType = new PetType();
		assertThat(petType).isNotNull();
	}

}