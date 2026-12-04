import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

/**
 * Currently FAILS. Its output is your task list.
 */
class ArchitectureTest {

    @Test
    void domainDoesNotImportInfrastructureOrWeb() throws Exception {

        List<String> violations = new ArrayList<>();

        try (Stream<Path> files =
                     Files.walk(Path.of("src/main/java/waypoint/domain"))) {

            for (Path p : files
                    .filter(f -> f.toString().endsWith(".java"))
                    .toList()) {

                for (String line : Files.readAllLines(p)) {

                    if (line.startsWith("import waypoint.infra")
                            || line.startsWith("import waypoint.web")) {

                        violations.add(
                                p.getFileName() + "  ->  " + line.trim()
                        );
                    }
                }
            }
        }

        assertTrue(
                violations.isEmpty(),
                "domain must not depend outward:\n"
                        + String.join("\n", violations)
        );
    }

    @Test
    void noStaticMutableState() throws Exception {

        List<String> violations = new ArrayList<>();

        try (Stream<Path> files =
                     Files.walk(Path.of("src/main/java/waypoint/domain"))) {

            for (Path p : files
                    .filter(f -> f.toString().endsWith(".java"))
                    .toList()) {

                List<String> lines = Files.readAllLines(p);

                for (int i = 0; i < lines.size(); i++) {

                    String line = lines.get(i).trim();

                    if (line.startsWith("import")
                            || line.startsWith("//")
                            || line.startsWith("*")
                            || line.startsWith("/*")) {
                        continue;
                    }

                    if (line.contains("static")
                            && !line.contains("final")
                            && line.contains("=")) {

                        violations.add(
                                p.getFileName()
                                        + ":" + (i + 1)
                                        + " -> " + line
                        );
                    }
                }
            }
        }

        assertTrue(
                violations.isEmpty(),
                "domain must not contain static mutable state:\n"
                        + String.join("\n", violations)
        );
    }
}
