package com.donyaep.calnotas.ui.components

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SentTextsTest {
    private val texts = SentTexts()

    @Test
    fun `un valor atrasado se reconoce como escrito por el campo`() {
        texts.sent("P")
        texts.sent("Pa")
        texts.sent("Par")

        assertTrue(texts.isEcho("Pa"))
        assertTrue(texts.isEcho("Par"))
    }

    @Test
    fun `vaciar desde el ViewModel no es un eco`() {
        texts.sent("4")
        texts.sent("4.5")
        assertTrue(texts.isEcho("4.5"))

        assertFalse(texts.isEcho(""))
    }

    @Test
    fun `un texto ya confirmado no se vuelve a tomar por eco`() {
        texts.sent("")
        texts.sent("4")
        assertTrue(texts.isEcho("4"))

        assertFalse(texts.isEcho(""))
    }

    @Test
    fun `un cambio del ViewModel descarta lo que estaba pendiente`() {
        texts.sent("9")
        assertFalse(texts.isEcho(""))

        assertFalse(texts.isEcho("9"))
    }
}
