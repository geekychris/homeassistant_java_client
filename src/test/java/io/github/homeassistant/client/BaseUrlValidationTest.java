package io.github.homeassistant.client;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** HAJAVA-2: the client must reject a base URL that is not an http(s) URL (documented as IllegalArgumentException). */
public class BaseUrlValidationTest {

    @Test
    public void rejectsBaseUrlWithoutHttpScheme() {
        assertThrows(IllegalArgumentException.class,
                () -> new HomeAssistantClient("invalid_url", "dummy-token", null));
    }
}
