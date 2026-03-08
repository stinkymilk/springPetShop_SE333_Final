package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.model.NamedEntity;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class PetTest {

	@Test
	void testSetBirthDate() {
		Pet pet = new Pet();
		LocalDate birthDate = LocalDate.of(2020, 1, 1);
		pet.setBirthDate(birthDate);
		assertThat(pet.getBirthDate()).isEqualTo(birthDate);
	}

	@Test
	void testGetBirthDate() {
		Pet pet = new Pet();
		assertThat(pet.getBirthDate()).isNull();
	}

	@Test
	void testSetType() {
		Pet pet = new Pet();
		PetType type = new PetType();
		type.setName("Dog");
		pet.setType(type);
		assertThat(pet.getType()).isEqualTo(type);
	}

	@Test
	void testGetType() {
		Pet pet = new Pet();
		assertThat(pet.getType()).isNull();
	}

}