package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class InvoiceStateRoom implements Serializable {

    @SerializedName("amount")
    private String amount;

    @SerializedName("currency")
    private String currency;

    @SerializedName("taxesAndFees")
    private String taxesAndFees;

    @SerializedName("total")
    private String total;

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

    public void setTaxesAndFees(String taxesAndFees) {
        this.taxesAndFees = taxesAndFees;
    }

    public BigDecimal getTaxesAndFees() {
        String str = this.taxesAndFees;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.taxesAndFees);
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public BigDecimal getTotal() {
        String str = this.total;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.total);
    }
}
