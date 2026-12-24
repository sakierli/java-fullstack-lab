package com.lab.w01;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SmokeCheckTest {

    @Test
    void greetingHandlesNormalAndBlankInput() {
        assertEquals("Ready for W01!", SmokeCheck.greeting(" W01 "));
        assertEquals("Ready for Java Full-Stack Lab!", SmokeCheck.greeting(""));
        assertEquals("Ready for Java Full-Stack Lab!", SmokeCheck.greeting(null));
    }

    @Test
    void safeSumHandlesNullElementsAndEmptyList() {
        assertEquals(0, SmokeCheck.safeSum(null));
        assertEquals(0, SmokeCheck.safeSum(Collections.emptyList()));
        assertEquals(15, SmokeCheck.safeSum(Arrays.asList(1, null, 2, 3, 4, 5)));
    }
}
