package org.example.ptit_cntt1_it210_session08_bai3.model;

import java.lang.annotation.Annotation;

public class WithDraw{

    private Long id;

    private Double withDraw;

    public WithDraw() {
    }

    public WithDraw(Long id, Double withDraw) {
        this.id = id;
        this.withDraw = withDraw;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getWithDraw() {
        return withDraw;
    }

    public void setWithDraw(Double withDraw) {
        this.withDraw = withDraw;
    }
}
