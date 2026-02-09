package kz.bank.util;

import kz.bank.exception.InvalidInputException;
import java.math.BigDecimal;

public class Validators {
    public static void notBlank(String s, String field){
        if (s == null || s.trim().isEmpty()) throw new InvalidInputException(field + " is blank");
    }
    public static void positive(BigDecimal v, String field){
        if (v == null || v.compareTo(BigDecimal.ZERO) <= 0) throw new InvalidInputException(field + " must be > 0");
    }
}
