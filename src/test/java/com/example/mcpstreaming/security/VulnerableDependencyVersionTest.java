package com.example.mcpstreaming.security;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/** MCPSTREAM-2: resolved dependency versions must be at or above the fixed versions. */
class VulnerableDependencyVersionTest {

    private static int[] version(String v) {
        Matcher m = Pattern.compile("(\\d+)\\.(\\d+)\\.(\\d+)").matcher(v);
        if (!m.find()) throw new IllegalArgumentException(v);
        return new int[] {Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))};
    }

    private static String resolved(Class<?> anchor, String artifact) throws Exception {
        String name = new File(anchor.getProtectionDomain().getCodeSource().getLocation().toURI()).getName();
        Matcher m = Pattern.compile("^" + Pattern.quote(artifact) + "-(\\d+\\.\\d+\\.\\d+).*\\.jar$").matcher(name);
        if (!m.matches()) throw new IllegalStateException("Unexpected jar " + name);
        return m.group(1);
    }

    private static void assertAtLeast(Class<?> anchor, String artifact, String min) throws Exception {
        String actual = resolved(anchor, artifact);
        int[] a = version(actual), b = version(min);
        int cmp = 0;
        for (int i = 0; i < 3 && cmp == 0; i++) cmp = Integer.compare(a[i], b[i]);
        assertTrue(cmp >= 0, artifact + " resolves to " + actual + " but advisories require >= " + min);
    }

    @Test
    void nettyHandlerIsPatched() throws Exception {
        assertAtLeast(io.netty.handler.ssl.SslHandler.class, "netty-handler", "4.1.137");
    }

    @Test
    void jacksonDatabindIsPatched() throws Exception {
        assertAtLeast(com.fasterxml.jackson.databind.ObjectMapper.class, "jackson-databind", "2.18.11");
    }

    @Test
    void springWebfluxIsPatched() throws Exception {
        assertAtLeast(org.springframework.web.reactive.function.client.WebClient.class, "spring-webflux", "6.1.14");
    }
}
