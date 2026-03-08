package org.springframework.samples.petclinic.vet;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class VetsTest {

	@Test
	void testConstructor() {
		Vets vets = new Vets();
		assertThat(vets).isNotNull();
	}

	@Test
	void testGetVetList() {
		Vets vets = new Vets();
		List<Vet> vetList = vets.getVetList();
		assertThat(vetList).isNotNull().isEmpty();
	}

}