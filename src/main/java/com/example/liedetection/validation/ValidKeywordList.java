package com.example.liedetection.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = KeywordListValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidKeywordList {
    String message() default "Keywords list must not be empty and each keyword must have a valid weight";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}