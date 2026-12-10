package org.informatics.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidEikValidator implements ConstraintValidator<ValidEik, String>  {
    @Override
    public boolean isValid(String eik, ConstraintValidatorContext context) {
        if (eik == null) {
            return true;    // @NotBlank catches it
        }
        if (!eik.matches("\\d{9}|\\d{13}")) {
            return false;
        }
        int[] d = eik.chars().map(c -> c - '0').toArray();

        // 9th digit
        int check9 = checksum(d, new int[]{1, 2, 3, 4, 5, 6, 7, 8}, new int[]{3, 4, 5, 6, 7, 8, 9, 10}, 0);
        if (d[8] != check9) {
            return false;
        }
        if (d.length == 9) {
            return true;
        }
        // 13th digit (on digits 9–12)
        int check13 = checksum(d, new int[]{2, 7, 3, 5}, new int[]{4, 9, 5, 7}, 8);
        return d[12] == check13;
    }

    private static int checksum(int[] d, int[] w1, int[] w2, int from) {
        int r = weightedSum(d, w1, from) % 11;
        if (r == 10) {
            r = weightedSum(d, w2, from) % 11;
            if (r == 10) {
                r = 0;
            }
        }
        return r;
    }

    private static int weightedSum(int[] d, int[] w, int from) {
        int sum = 0;
        for (int i = 0; i < w.length; i++) {
            sum += d[from + i] * w[i];
        }
        return sum;
    }
}
