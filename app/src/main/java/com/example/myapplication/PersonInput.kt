package com.example.myapplication

data class PersonFields(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String
)

enum class PersonInputError {
    REQUIRED,
    NAME_TOO_LONG,
    PHONE_INVALID
}

object PersonInput {
    const val MAX_NAME_LENGTH = 50
    const val MAX_PHONE_LENGTH = 20
    private const val MIN_DIGITS = 6
    private const val MAX_DIGITS = 15

    fun errorFor(firstName: String, lastName: String, phoneNumber: String): PersonInputError? {
        val first = firstName.trim()
        val last = lastName.trim()
        val phone = phoneNumber.trim()
        if (first.isEmpty() || last.isEmpty() || phone.isEmpty()) {
            return PersonInputError.REQUIRED
        }
        if (first.length > MAX_NAME_LENGTH || last.length > MAX_NAME_LENGTH) {
            return PersonInputError.NAME_TOO_LONG
        }
        if (!isValidPhone(phone)) {
            return PersonInputError.PHONE_INVALID
        }
        return null
    }

    fun fields(firstName: String, lastName: String, phoneNumber: String): PersonFields {
        return PersonFields(
            firstName.trim(),
            lastName.trim(),
            phoneNumber.trim()
        )
    }

    private fun isValidPhone(phone: String): Boolean {
        if (phone.length > MAX_PHONE_LENGTH) return false
        val digits = phone.count { it.isDigit() }
        if (digits < MIN_DIGITS || digits > MAX_DIGITS) return false
        var plusCount = 0
        for (char in phone) {
            when {
                char.isDigit() || char == ' ' || char == '-' || char == '(' || char == ')' -> Unit
                char == '+' -> plusCount += 1
                else -> return false
            }
        }
        if (plusCount > 1) return false
        if (plusCount == 1 && !phone.startsWith('+')) return false
        return true
    }
}
