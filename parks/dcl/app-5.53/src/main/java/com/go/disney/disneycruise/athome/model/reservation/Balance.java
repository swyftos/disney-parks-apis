package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Balance implements Serializable {

    @SerializedName("currency")
    private String currency;

    @SerializedName("due")
    private String due;

    @SerializedName("dueDate")
    private String dueDate;

    @SerializedName("modifiable")
    private boolean modifiable;

    @SerializedName("paid")
    private String paid;

    @SerializedName("total")
    private String total;

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCurrency() {
        return this.currency;
    }

    public void setDue(String due) {
        this.due = due;
    }

    public BigDecimal getDue() {
        String str = this.due;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.due);
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getDueDate() {
        return this.dueDate;
    }

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public void setPaid(String paid) {
        this.paid = paid;
    }

    public BigDecimal getPaid() {
        String str = this.paid;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new BigDecimal(this.paid);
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
