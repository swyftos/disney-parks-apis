package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
