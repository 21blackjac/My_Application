package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PersonInputTest {

    @Test
    fun acceptsTypicalContact() {
        assertNull(PersonInput.errorFor("Ada", "Lovelace", "0600000000"))
    }

    @Test
    fun trimsBeforeChecking() {
        assertNull(PersonInput.errorFor("  Ada  ", "  Lovelace ", " 06 00 00 00 00 "))
        val fields = PersonInput.fields("  Ada  ", "  Lovelace ", " 06 00 00 00 00 ")
        assertEquals("Ada", fields.firstName)
        assertEquals("Lovelace", fields.lastName)
        assertEquals("06 00 00 00 00", fields.phoneNumber)
    }

    @Test
    fun acceptsNameAtMaxLengthAndSixDigits() {
        val name = "A".repeat(PersonInput.MAX_NAME_LENGTH)
        assertNull(PersonInput.errorFor(name, name, "123456"))
    }

    @Test
    fun rejectsBlankFields() {
        assertEquals(PersonInputError.REQUIRED, PersonInput.errorFor("", "Lovelace", "0600000000"))
        assertEquals(PersonInputError.REQUIRED, PersonInput.errorFor("Ada", "   ", "0600000000"))
        assertEquals(PersonInputError.REQUIRED, PersonInput.errorFor("Ada", "Lovelace", ""))
    }

    @Test
    fun rejectsLongName() {
        val longName = "A".repeat(PersonInput.MAX_NAME_LENGTH + 1)
        assertEquals(
            PersonInputError.NAME_TOO_LONG,
            PersonInput.errorFor(longName, "Lovelace", "0600000000")
        )
        assertEquals(
            PersonInputError.NAME_TOO_LONG,
            PersonInput.errorFor("Ada", longName, "0600000000")
        )
    }

    @Test
    fun rejectsBadPhone() {
        assertEquals(PersonInputError.PHONE_INVALID, PersonInput.errorFor("Ada", "Lovelace", "12345"))
        assertEquals(PersonInputError.PHONE_INVALID, PersonInput.errorFor("Ada", "Lovelace", "abcdefgh"))
        assertEquals(PersonInputError.PHONE_INVALID, PersonInput.errorFor("Ada", "Lovelace", "0600000000x"))
        assertEquals(PersonInputError.PHONE_INVALID, PersonInput.errorFor("Ada", "Lovelace", "06+00000000"))
        assertEquals(
            PersonInputError.PHONE_INVALID,
            PersonInput.errorFor("Ada", "Lovelace", "1".repeat(16))
        )
    }

    @Test
    fun acceptsInternationalPhone() {
        assertNull(PersonInput.errorFor("Jean", "Dupont", "+212600000000"))
        assertNull(PersonInput.errorFor("Jean", "Dupont", "+1 (555) 010-0199"))
    }
}
