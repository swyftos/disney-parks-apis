package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes5.dex */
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
