package org.example.ptit_cntt1_it210_session08_bai3.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ptit_cntt1_it210_session08_bai3.model.WithDraw;

public class MultipleOfTenThousandValid implements ConstraintValidator<MultipleOfTenThousand, Double > {
    @Override
    public boolean isValid(Double value, ConstraintValidatorContext context) {
        if (value == null){
            return true;
        }
        return value % 10000 == 0;
    }
}
