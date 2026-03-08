package org.springframework.samples.petclinic.system;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.system.WelcomeController;

import static org.assertj.core.api.Assertions.assertThat;

class WelcomeControllerTest {

	private final WelcomeController controller = new WelcomeController();

	@Test
	void testConstructor() {
		assertThat(controller).isNotNull();
	}

	@Test
	void testWelcome() {
		String result = controller.welcome();
		assertThat(result).isEqualTo("welcome");
	}

}