package ch.springframeworkguru.spring6webapp.h2.console;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class H2ConsoleIntegrationTest {

    @Test
    void h2ConsoleShouldBeAccessible(@Autowired RestTestClient restTestClient) {
        restTestClient.get()
            .uri("/h2-console/")
            .exchange()
            .expectStatus()
            .isOk()
            .expectBody(String.class)
            .value(body -> assertThat(body).contains("<title>H2 Console</title>"));
    }

}