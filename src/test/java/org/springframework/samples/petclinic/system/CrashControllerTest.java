package org.springframework.samples.petclinic.system;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.system.CrashController;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CrashControllerTest {

	private final CrashController controller = new CrashController();

	@Test
	void testConstructor() {
		assertThat(controller).isNotNull();
	}

	@Test
	void testTriggerException() {
		assertThatThrownBy(() -> controller.triggerException()).isInstanceOf(RuntimeException.class)
			.hasMessage("Expected: controller used to showcase what happens when an exception is thrown");
	}

}