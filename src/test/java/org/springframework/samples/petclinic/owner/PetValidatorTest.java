package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.owner.PetType;
import org.springframework.validation.Errors;
import org.springframework.validation.MapBindingResult;

import java.time.LocalDate;
import java.util.HashMap;

import static org.assertj.core.api.Assertions.assertThat;

class PetValidatorTest {

	private final PetValidator validator = new PetValidator();

	@Test
	void testConstructor() {
		assertThat(validator).isNotNull();
	}

	@Test
	void testSupports() {
		assertThat(validator.supports(Pet.class)).isTrue();
		assertThat(validator.supports(String.class)).isFalse();
	}

	@Test
	void testValidateValidPet() {
		Pet pet = new Pet();
		pet.setName("Fluffy");
		pet.setBirthDate(LocalDate.now().minusDays(1));
		PetType type = new PetType();
		type.setName("Dog");
		pet.setType(type);

		Errors errors = new MapBindingResult(new HashMap<>(), "pet");
		validator.validate(pet, errors);
		assertThat(errors.getErrorCount()).isEqualTo(0);
	}

	@Test
	void testValidateInvalidPet() {
		Pet pet = new Pet();
		// No name, no birth date, no type

		Errors errors = new MapBindingResult(new HashMap<>(), "pet");
		validator.validate(pet, errors);
		assertThat(errors.getErrorCount()).isEqualTo(3); // name, birthDate, type
	}

	@Test
	void testValidateFutureBirthDate() {
		Pet pet = new Pet();
		pet.setName("Fluffy");
		pet.setBirthDate(LocalDate.now().plusDays(1));
		PetType type = new PetType();
		type.setName("Dog");
		pet.setType(type);

		Errors errors = new MapBindingResult(new HashMap<>(), "pet");
		validator.validate(pet, errors);
		assertThat(errors.getErrorCount()).isEqualTo(1);
		assertThat(errors.getFieldError("birthDate")).isNotNull();
	}

}