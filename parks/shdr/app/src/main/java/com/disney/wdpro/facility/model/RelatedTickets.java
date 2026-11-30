package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RelatedTickets implements Serializable {
    private String categoryId;
    private String productTypeId;

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public void setCategoryId(String str) {
        this.categoryId = str;
    }

    public void setProductTypeId(String str) {
        this.productTypeId = str;
    }
}
