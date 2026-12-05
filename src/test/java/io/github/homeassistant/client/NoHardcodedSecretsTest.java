package io.github.homeassistant.client;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Guards against credentials being committed in test sources. Never prints matched values. */
public class NoHardcodedSecretsTest {

    // JWT-shaped literal (Home Assistant long-lived access tokens are JWTs)
    private static final Pattern JWT = Pattern.compile("eyJ[A-Za-z0-9_-]{10,}\\.[A-Za-z0-9_-]{10,}\\.[A-Za-z0-9_-]{10,}");

    @Test
    public void testNoTokenLiteralInTestSources() throws IOException {
        List<String> offenders;
        try (Stream<Path> files = Files.walk(Paths.get("src/test"))) {
            offenders = files.filter(p -> p.toString().endsWith(".java"))
                    .filter(p -> {
                        try {
                            return JWT.matcher(Files.readString(p)).find();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .map(Path::toString)
                    .collect(Collectors.toList());
        }
        assertTrue(offenders.isEmpty(), "Token-like literal found in test sources: " + offenders);
    }
}
