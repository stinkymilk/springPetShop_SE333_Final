/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.util.Assert;

/**
 * Test class for {@link Owner}
 *
 * @author
 */
class OwnerTest {

	@Test
	void shouldReturnAddress() {
		Owner owner = new Owner();
		owner.setAddress("123 Main St");
		assertThat(owner.getAddress()).isEqualTo("123 Main St");
	}

	@Test
	void shouldSetAddress() {
		Owner owner = new Owner();
		owner.setAddress("123 Main St");
		assertThat(owner.getAddress()).isEqualTo("123 Main St");
	}

	@Test
	void shouldReturnCity() {
		Owner owner = new Owner();
		owner.setCity("Anytown");
		assertThat(owner.getCity()).isEqualTo("Anytown");
	}

	@Test
	void shouldSetCity() {
		Owner owner = new Owner();
		owner.setCity("Anytown");
		assertThat(owner.getCity()).isEqualTo("Anytown");
	}

	@Test
	void shouldReturnTelephone() {
		Owner owner = new Owner();
		owner.setTelephone("1234567890");
		assertThat(owner.getTelephone()).isEqualTo("1234567890");
	}

	@Test
	void shouldSetTelephone() {
		Owner owner = new Owner();
		owner.setTelephone("1234567890");
		assertThat(owner.getTelephone()).isEqualTo("1234567890");
	}

	@Test
	void shouldReturnPets() {
		Owner owner = new Owner();
		List<Pet> pets = owner.getPets();
		assertThat(pets).isNotNull();
		assertThat(pets).isEmpty();
	}

	@Test
	void shouldAddPet() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);
		assertThat(owner.getPets()).contains(pet);
	}

	@Test
	void shouldNotAddPetIfNotNew() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setId(1);
		pet.setName("Fluffy");
		owner.addPet(pet);
		assertThat(owner.getPets()).doesNotContain(pet);
	}

	@Test
	void shouldGetPetByName() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);
		assertThat(owner.getPet("Fluffy")).isEqualTo(pet);
	}

	@Test
	void shouldGetPetByNameIgnoreCase() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);
		assertThat(owner.getPet("fluffy")).isEqualTo(pet);
	}

	@Test
	void shouldReturnNullWhenPetNotFoundByName() {
		Owner owner = new Owner();
		assertThat(owner.getPet("Fluffy")).isNull();
	}

	@Test
	void shouldGetPetById() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setId(1);
		pet.setName("Fluffy");
		owner.getPets().add(pet);
		assertThat(owner.getPet(1)).isEqualTo(pet);
	}

	@Test
	void shouldReturnNullWhenPetNotFoundById() {
		Owner owner = new Owner();
		assertThat(owner.getPet(1)).isNull();
	}

	@Test
	void shouldGetPetByNameIgnoringNew() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);
		assertThat(owner.getPet("Fluffy", true)).isNull();
	}

	@Test
	void shouldGetPetByNameNotIgnoringNew() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);
		assertThat(owner.getPet("Fluffy", false)).isEqualTo(pet);
	}

	@Test
	void shouldReturnToString() {
		Owner owner = new Owner();
		owner.setId(1);
		owner.setFirstName("John");
		owner.setLastName("Doe");
		owner.setAddress("123 Main St");
		owner.setCity("Anytown");
		owner.setTelephone("1234567890");
		assertThat(owner.toString()).matches(
				"\\[Owner@[0-9a-f]+ id = 1, new = false, lastName = 'Doe', firstName = 'John', address = '123 Main St', city = 'Anytown', telephone = '1234567890'\\]");
	}

	@Test
	void shouldAddVisit() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setId(1);
		pet.setName("Fluffy");
		owner.getPets().add(pet);
		Visit visit = new Visit();
		visit.setDescription("Checkup");
		owner.addVisit(1, visit);
		assertThat(pet.getVisits()).contains(visit);
	}

	@Test
	void shouldThrowExceptionWhenPetIdIsNullInAddVisit() {
		Owner owner = new Owner();
		Visit visit = new Visit();
		assertThatThrownBy(() -> owner.addVisit(null, visit)).isInstanceOf(IllegalArgumentException.class)
			.hasMessage("Pet identifier must not be null!");
	}

	@Test
	void shouldThrowExceptionWhenVisitIsNullInAddVisit() {
		Owner owner = new Owner();
		assertThatThrownBy(() -> owner.addVisit(1, null)).isInstanceOf(IllegalArgumentException.class)
			.hasMessage("Visit must not be null!");
	}

	@Test
	void shouldThrowExceptionWhenPetNotFoundInAddVisit() {
		Owner owner = new Owner();
		Visit visit = new Visit();
		assertThatThrownBy(() -> owner.addVisit(1, visit)).isInstanceOf(IllegalArgumentException.class)
			.hasMessage("Invalid Pet identifier!");
	}

}