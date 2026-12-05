package io.github.homeassistant.client;

import io.github.homeassistant.auth.AuthenticationManager;
import io.github.homeassistant.model.Event;
import io.github.homeassistant.model.Service;
import io.github.homeassistant.model.State;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class LocalRealTest {

    private static final String DEFAULT_URL = "http://homeassistant.local:8123";
    private static final String ENTITY_ID = "light.living_room";
    private static final String DOMAIN = "light";
    private static final String SERVICE = "turn_on";
    private static final String EVENT_TYPE = "custom_event";

    @Test
    public void d(){
            String dateString = "2025-03-25T04:50:56.076866+00:00";
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSxxx");
            ZonedDateTime zdt = ZonedDateTime.parse(dateString, formatter);
            System.out.println(zdt);

    }

    @Test
    public void testA() throws AuthenticationManager.AuthenticationException, HomeAssistantException {
        // Live test: needs a real Home Assistant. Skipped (not failed) when HA_TOKEN is unset.
        String token = System.getenv("HA_TOKEN");
        Assumptions.assumeTrue(token != null && !token.isBlank(), "HA_TOKEN not set; skipping live Home Assistant test");
        String url = System.getenv("HA_URL");
        if (url == null || url.isBlank()) {
            url = DEFAULT_URL;
        }

        HomeAssistantClient hac = new HomeAssistantClient(url, token, null);
        State state = hac.getState("binary_sensor.tz3000_gntwytxo_ts0203_opening");

        List<State> states = hac.getStates();
        //List<Event> events = hac.getEvents();
        Map<String, Map<String, Service>> services = hac.getServices();
        System.out.println();
    }
}
