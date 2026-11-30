package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class OrderProductCategoryInfo implements Serializable {
    private static final long serialVersionUID = 1;
    private String categoryId;
    private String name;

    public OrderProductCategoryInfo(String str, String str2) {
        this.categoryId = str;
        this.name = str2;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getName() {
        return this.name;
    }
}
