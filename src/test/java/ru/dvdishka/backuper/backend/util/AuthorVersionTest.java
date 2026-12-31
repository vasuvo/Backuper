package ru.dvdishka.backuper.backend.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * ATDisc C3: our version suffix doesn't count as outdated.
 */
class AuthorVersionTest {

    @Test
    void dropsOnlyOurSuffix() {
        assertEquals("4.1.3", AdminInfoUtils.authorVersion("4.1.3-atdisc.12"));
        assertEquals("4.1.3", AdminInfoUtils.authorVersion("4.1.3"));
    }
}
