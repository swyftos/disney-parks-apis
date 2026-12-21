package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Cost implements Serializable {

    @SerializedName("amount")
    private String amount;

    @SerializedName("currency")
    private String currency;

    @SerializedName(AnalyticsConstants.TAXES_ACTION)
    private String taxes;

    @SerializedName("totalBookedGuests")
    private int totalBookedGuests;

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        String str = this.amount;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.amount);
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCurrency() {
        return this.currency;
    }

    public BigDecimal getTaxes() {
        String str = this.taxes;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.taxes);
    }

    public void setTaxes(String taxes) {
        this.taxes = taxes;
    }

    public int getTotalBookedGuests() {
        return this.totalBookedGuests;
    }

    public void setTotalBookedGuests(int totalBookedGuests) {
        this.totalBookedGuests = totalBookedGuests;
    }
}
