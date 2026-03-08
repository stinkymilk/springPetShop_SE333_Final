package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.samples.petclinic.owner.PetTypeFormatter;
import org.springframework.samples.petclinic.owner.PetTypeRepository;

import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PetTypeFormatterTest {

	private final PetTypeRepository petTypeRepository = Mockito.mock(PetTypeRepository.class);

	private final PetTypeFormatter formatter = new PetTypeFormatter(petTypeRepository);

	@Test
	void testConstructor() {
		assertThat(formatter).isNotNull();
	}

	@Test
	void testPrint() {
		PetType petType = new PetType();
		petType.setName("Dog");
		String result = formatter.print(petType, Locale.ENGLISH);
		assertThat(result).isEqualTo("Dog");
	}

	@Test
	void testPrintNull() {
		String result = formatter.print(null, Locale.ENGLISH);
		assertThat(result).isEqualTo("<null>");
	}

	@Test
	void testParse() throws ParseException {
		PetType catType = new PetType();
		catType.setName("Cat");
		PetType dogType = new PetType();
		dogType.setName("Dog");
		List<PetType> petTypes = Arrays.asList(catType, dogType);
		Mockito.when(petTypeRepository.findPetTypes()).thenReturn(petTypes);
		PetType result = formatter.parse("Cat", Locale.ENGLISH);
		assertThat(result).isEqualTo(catType);
	}

	@Test
	void testParseNotFound() {
		List<PetType> petTypes = Arrays.asList();
		Mockito.when(petTypeRepository.findPetTypes()).thenReturn(petTypes);
		assertThatThrownBy(() -> formatter.parse("Unknown", Locale.ENGLISH)).isInstanceOf(ParseException.class)
			.hasMessage("type not found: Unknown");
	}

}