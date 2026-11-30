package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes5.dex */
public class Insurance implements Serializable {

    @SerializedName("amount")
    private String amount;

    @SerializedName("currency")
    private String currency;

    @SerializedName("declined")
    private boolean declined;

    @SerializedName("modifiable")
    private boolean modifiable;

    @SerializedName("partiallyDeclined")
    private boolean partiallyDeclined;

    @SerializedName("totalCoveredGuests")
    private int totalCoveredGuests;

    public void setDeclined(boolean declined) {
        this.declined = declined;
    }

    public boolean isDeclined() {
        return this.declined;
    }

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

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public void setPartiallyDeclined(boolean partiallyDeclined) {
        this.partiallyDeclined = partiallyDeclined;
    }

    public boolean isPartiallyDeclined() {
        return this.partiallyDeclined;
    }

    public void setTotalCoveredGuests(int totalCoveredGuests) {
        this.totalCoveredGuests = totalCoveredGuests;
    }

    public int getTotalCoveredGuests() {
        return this.totalCoveredGuests;
    }
}
