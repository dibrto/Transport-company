package org.informatics.validators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidEikValidatorTest {

    private final ValidEikValidator validator = new ValidEikValidator();

    @ParameterizedTest
    @ValueSource(strings = {
            "000695406",        // real EIKs
            "831919536",
            "121830616",
            "100000001",        // 9 digits, check digit from the first weights
            "100000086",        // 9 digits, first remainder 10 -> second weights
            "100000550",        // 9 digits, both remainders 10 -> check digit 0
            "1000000010002",    // 13 digits, check digit from the first weights
            "1000000010062",    // 13 digits, first remainder 10 -> second weights
            "1000000011090"     // 13 digits, both remainders 10 -> check digit 0
    })
    void givenValidEik_whenValidate_thenTrue(String eik) {
        assertTrue(validator.isValid(eik, null));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "123456789",        // 9 digits, wrong check digit
            "100000087",        // wrong check digit (second weights case)
            "100000551",        // wrong check digit (both remainders 10 case)
            "1000000010003",    // 13 digits, wrong 13th digit
            "1000000010063",
            "1000000011091",
            "1000000020002",    // 13 digits, wrong 9th digit
            "12345678",         // 8 digits
            "1000000010",       // 10 digits
            "100000001000",     // 12 digits
            "10000000100020",   // 14 digits
            "10000000A",        // not only digits
            "",
            " "
    })
    void givenInvalidEik_whenValidate_thenFalse(String eik) {
        assertFalse(validator.isValid(eik, null));
    }

    @Test
    void givenNull_whenValidate_thenTrue() {
        // null is left to @NotBlank
        assertTrue(validator.isValid(null, null));
    }
}
