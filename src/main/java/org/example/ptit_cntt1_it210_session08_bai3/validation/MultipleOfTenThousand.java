package org.example.ptit_cntt1_it210_session08_bai3.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD) // chỉ áp dụng cho thuộc tính
@Retention(RetentionPolicy.RUNTIME) // Hoạt động khi runtime
@Constraint(validatedBy = MultipleOfTenThousandValid.class)
public @interface MultipleOfTenThousand {
    String message() default "Số tiền cần rút phải chia hết cho 10.000";
    Class<?>[] groups()  default {};
    Class<? extends Payload>[] payload() default {};
}
