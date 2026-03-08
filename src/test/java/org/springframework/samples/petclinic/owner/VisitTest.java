package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class VisitTest {

	@Test
	void testSetDate() {
		Visit visit = new Visit();
		LocalDate date = LocalDate.of(2020, 1, 1);
		visit.setDate(date);
		assertThat(visit.getDate()).isEqualTo(date);
	}

	@Test
	void testGetDate() {
		Visit visit = new Visit();
		assertThat(visit.getDate()).isNotNull();
	}

}