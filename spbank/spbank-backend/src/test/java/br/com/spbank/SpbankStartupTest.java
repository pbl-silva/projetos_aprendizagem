package br.com.spbank;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

@EnabledIfEnvironmentVariable(named = "SPBANK_STARTUP_DB_URL", matches = ".+")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
class SpbankStartupTest {

    @DynamicPropertySource
    static void isolatedDatabase(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> System.getenv("SPBANK_STARTUP_DB_URL"));
        registry.add("spring.datasource.username", () -> System.getenv("SPBANK_STARTUP_DB_USER"));
        registry.add("spring.datasource.password", () -> System.getenv("SPBANK_STARTUP_DB_PASSWORD"));
    }

    @Autowired
    private ApplicationContext context;

    @Test
    void startsCompleteContextWithExternalIntegrationBeans() {
        assertThat(context.getBean("postalCodeController")).isNotNull();
        assertThat(context.getBean("viaCepPostalCodeProvider")).isNotNull();
        assertThat(context.getBean("marketRatesController")).isNotNull();
        assertThat(context.getBean("brasilApiMarketRatesProvider")).isNotNull();
    }
}
