package com.tmplayer.ui.browse

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Presentation rules only; selection and D-pad behavior are covered by EpisodeVersionsPickerTest. */
class CompactVersionPickerTest {
    @Test
    fun `Indian language codes fit the compact metadata line in the input order`() {
        assertEquals("MAL / TAM / TEL / KAN / HIN", compactCopyLanguages(listOf("ml", "ta", "te", "kn", "hi")))
        assertEquals("ENG / MAL", compactCopyLanguages(listOf("en", "ML", "ml")))
    }

    @Test
    fun `missing and malformed language data are not displayed as known languages`() {
        assertNull(compactCopyLanguages(emptyList()))
        assertNull(compactCopyLanguages(listOf("", "und", "???", "zz", "123", "x".repeat(10_000))))
        assertEquals("MAL", compactCopyLanguages(listOf("???", "ml", "zz")))
    }

    @Test
    fun `shared metadata is moved to the footer only if every version has the same known fact`() {
        assertEquals("WEB-DL", commonCopyFact(listOf("WEB-DL", "WEB-DL")))
        assertNull(commonCopyFact(listOf("WEB-DL", "Blu-ray")))
        assertNull(commonCopyFact(listOf("WEB-DL", null)))
        assertNull(commonCopyFact(listOf(null, null)))
        assertNull(commonCopyFact(emptyList()))
        assertNull(commonCopyFact(listOf(" ", " ")))
    }

    @Test
    fun `resolution labels retain other and unknown qualities`() {
        assertEquals("4K ULTRA HD", compactQualityHeading("4K", "Unknown"))
        assertEquals("1080p FULL HD", compactQualityHeading("1080p", "Unknown"))
        assertEquals("720p HD", compactQualityHeading("720p", "Unknown"))
        assertEquals("480p", compactQualityHeading("480p", "Unknown"))
        assertEquals("Unknown", compactQualityHeading(null, "Unknown"))
    }
}
