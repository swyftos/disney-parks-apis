package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes5.dex */
public class PaymentSchedule implements Serializable {

    @SerializedName("amount")
    private String amount;

    @SerializedName("dueDate")
    private String dueDate;

    @SerializedName("dueType")
    private String dueType;

    public String getDueType() {
        return this.dueType;
    }

    public void setDueType(String dueType) {
        this.dueType = dueType;
    }

    public String getDueDate() {
        return this.dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public BigDecimal getAmount() {
        String str = this.amount;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.amount);
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
