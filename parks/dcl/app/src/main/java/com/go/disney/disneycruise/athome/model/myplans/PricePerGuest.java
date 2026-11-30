package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes5.dex */
public class PricePerGuest implements Serializable {

    @SerializedName("id")
    @Expose
    private String id;

    @SerializedName("price")
    @Expose
    private String price;

    public String getID() {
        return this.id;
    }

    public void setID(String value) {
        this.id = value;
    }

    public BigDecimal getPrice() {
        String str = this.price;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.price);
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
