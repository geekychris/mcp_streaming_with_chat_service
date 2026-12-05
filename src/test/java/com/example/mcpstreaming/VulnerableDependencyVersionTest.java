package com.example.mcpstreaming;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.cfg.PackageVersion;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/** MCPSTREAM-2: runtime dependencies must be at or above the versions that fix the reported advisories. */
class VulnerableDependencyVersionTest {

    private static int[] parse(String v) {
        Matcher m = Pattern.compile("(\\d+)\\.(\\d+)\\.(\\d+)").matcher(v);
        if (!m.find()) throw new IllegalArgumentException("Unparseable version: " + v);
        return new int[] {Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))};
    }

    private static void assertAtLeast(String name, String actual, String minimum) {
        int[] a = parse(actual), b = parse(minimum);
        int cmp = 0;
        for (int i = 0; i < 3 && cmp == 0; i++) cmp = Integer.compare(a[i], b[i]);
        assertTrue(cmp >= 0, name + " is " + actual + " but must be >= " + minimum);
    }

    @Test
    void jacksonDatabindIsPatched() {
        assertAtLeast("jackson-databind", PackageVersion.VERSION.toString(), "2.18.11");
    }

    @Test
    void commonsLang3IsPatched() {
        assertAtLeast("commons-lang3", org.apache.commons.lang3.SystemUtils.class.getPackage().getImplementationVersion(), "3.18.0");
    }

    @Test
    void springWebIsPatched() {
        assertAtLeast("spring-web", org.springframework.http.HttpStatus.class.getPackage().getImplementationVersion(), "6.1.14");
    }
}
