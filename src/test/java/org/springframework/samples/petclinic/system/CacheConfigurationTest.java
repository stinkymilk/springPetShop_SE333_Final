package org.springframework.samples.petclinic.system;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.system.CacheConfiguration;

import javax.cache.configuration.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

class CacheConfigurationTest {

	private final CacheConfiguration config = new CacheConfiguration();

	@Test
	void testConstructor() {
		assertThat(config).isNotNull();
	}

	@Test
	void testPetclinicCacheConfigurationCustomizer() {
		assertThat(config.petclinicCacheConfigurationCustomizer()).isNotNull();
	}

}