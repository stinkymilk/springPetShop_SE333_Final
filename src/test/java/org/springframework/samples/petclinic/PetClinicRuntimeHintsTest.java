package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.samples.petclinic.PetClinicRuntimeHints;

import java.lang.reflect.Constructor;

import static org.assertj.core.api.Assertions.assertThat;

class PetClinicRuntimeHintsTest {

	@Test
	void testConstructor() throws Exception {
		Constructor<PetClinicRuntimeHints> constructor = PetClinicRuntimeHints.class.getDeclaredConstructor();
		constructor.setAccessible(true);
		PetClinicRuntimeHints hints = constructor.newInstance();
		assertThat(hints).isNotNull();
	}

	@Test
	void testRegisterHints() throws Exception {
		Constructor<PetClinicRuntimeHints> constructor = PetClinicRuntimeHints.class.getDeclaredConstructor();
		constructor.setAccessible(true);
		PetClinicRuntimeHints hints = constructor.newInstance();
		RuntimeHints runtimeHints = new RuntimeHints();
		ClassLoader classLoader = getClass().getClassLoader();
		hints.registerHints(runtimeHints, classLoader);
		// Since it's void, just ensure no exception
		assertThat(runtimeHints).isNotNull();
	}

}