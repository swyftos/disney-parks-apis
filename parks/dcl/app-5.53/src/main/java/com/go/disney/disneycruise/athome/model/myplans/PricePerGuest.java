package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PricePerGuest implements Serializable {

    @SerializedName(AnalyticsConstants.EVENT_ID)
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
