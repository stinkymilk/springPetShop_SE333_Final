package org.springframework.samples.petclinic.vet;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.owner.PetType;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class VetTest {

	@Test
	void testConstructor() {
		Vet vet = new Vet();
		assertThat(vet).isNotNull();
	}

	@Test
	void testGetSpecialtiesInternal() {
		Vet vet = new Vet();
		assertThat(vet.getSpecialtiesInternal()).isNotNull().isEmpty();
	}

	@Test
	void testGetSpecialties() {
		Vet vet = new Vet();
		Specialty specialty = new Specialty();
		specialty.setName("Surgery");
		vet.addSpecialty(specialty);
		List<Specialty> specialties = vet.getSpecialties();
		assertThat(specialties).hasSize(1);
		assertThat(specialties.get(0).getName()).isEqualTo("Surgery");
	}

	@Test
	void testGetNrOfSpecialties() {
		Vet vet = new Vet();
		assertThat(vet.getNrOfSpecialties()).isEqualTo(0);
		Specialty specialty = new Specialty();
		vet.addSpecialty(specialty);
		assertThat(vet.getNrOfSpecialties()).isEqualTo(1);
	}

	@Test
	void testAddSpecialty() {
		Vet vet = new Vet();
		Specialty specialty = new Specialty();
		specialty.setName("Dentistry");
		vet.addSpecialty(specialty);
		assertThat(vet.getSpecialties()).hasSize(1);
		assertThat(vet.getSpecialties().get(0).getName()).isEqualTo("Dentistry");
	}

}