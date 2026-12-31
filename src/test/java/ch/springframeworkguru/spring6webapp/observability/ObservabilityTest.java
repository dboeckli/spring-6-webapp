package ch.springframeworkguru.spring6webapp.observability;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import ch.springframeworkguru.spring6webapp.controller.AuthorController;
import ch.springframeworkguru.spring6webapp.controller.BookController;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.micrometer.metrics.test.autoconfigure.AutoConfigureMetrics;
import org.springframework.boot.micrometer.tracing.test.autoconfigure.AutoConfigureTracing;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@AutoConfigureMetrics
@AutoConfigureTracing
public class ObservabilityTest {

    @Test
    void test_logMessage_in_AuthorController_viaLogbackAppender(@Autowired RestTestClient restTestClient) {
        Logger logger = (Logger) LoggerFactory.getLogger(AuthorController.class);
        ListAppender<ILoggingEvent> listAppender = new ListAppender<>();
        listAppender.start();
        logger.addAppender(listAppender);

        restTestClient.get().uri("/authors").exchange().expectStatus().isOk();

        List<ILoggingEvent> logEvents = listAppender.list;
        assertAll(() -> assertNotNull(logEvents), () -> assertEquals(1, logEvents.size()),
                () -> assertThat(logEvents.getFirst().getFormattedMessage()).isEqualTo("Authors requested"),
                () -> assertThat(logEvents.getFirst().getMDCPropertyMap().get("traceId")).isNotBlank()
                    .matches("[0-9a-f]{32}"),
                () -> assertThat(logEvents.getFirst().getMDCPropertyMap().get("spanId")).as("span_id")
                    .isNotBlank()
                    .matches("[0-9a-f]{16}"));

        logger.detachAppender(listAppender);
        listAppender.stop();
    }

    @Test
    void test_logMessage_in_BookController_viaLogbackAppender(@Autowired RestTestClient restTestClient) {
        Logger logger = (Logger) LoggerFactory.getLogger(BookController.class);
        ListAppender<ILoggingEvent> listAppender = new ListAppender<>();
        listAppender.start();
        logger.addAppender(listAppender);

        restTestClient.get().uri("/books").exchange().expectStatus().isOk();

        List<ILoggingEvent> logEvents = listAppender.list;
        assertAll(() -> assertNotNull(logEvents), () -> assertEquals(1, logEvents.size()),
                () -> assertThat(logEvents.getFirst().getFormattedMessage()).isEqualTo("Books requested"),
                () -> assertThat(logEvents.getFirst().getMDCPropertyMap().get("traceId")).isNotBlank()
                    .matches("[0-9a-f]{32}"),
                () -> assertThat(logEvents.getFirst().getMDCPropertyMap().get("spanId")).as("span_id")
                    .isNotBlank()
                    .matches("[0-9a-f]{16}"));

        logger.detachAppender(listAppender);
        listAppender.stop();
    }

}
