package org.example.ptit_cntt1_it210_session08_bai3.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.example.ptit_cntt1_it210_session08_bai3.validation.MultipleOfTenThousand;

public class WithDrawDTO {

    @NotNull(message = "Vui lòng nhập số tiền cần rút") // Thêm dòng này
    @MultipleOfTenThousand(message = "Số tiền phải là bội số của 10.000")
    @Min(value = 10000, message = "Số tiền rút tối thiểu là 10.000") // Nên để tối thiểu là 10k
    @Max(value = 100000000, message = "Chỉ cho phép rút số tiền dưới 100.000.000")
    private Double withDraw;

    public WithDrawDTO() {
    }

    public WithDrawDTO(Double withDraw) {
        this.withDraw = withDraw;
    }

    public Double getWithDraw() {
        return withDraw;
    }

    public void setWithDraw(Double withDraw) {
        this.withDraw = withDraw;
    }
}
