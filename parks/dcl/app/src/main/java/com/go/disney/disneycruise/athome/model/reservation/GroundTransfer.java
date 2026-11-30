package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class GroundTransfer implements Serializable {

    @SerializedName("declined")
    private boolean declined;

    @SerializedName("modifiable")
    private boolean modifiable;

    @SerializedName("paid")
    private Cost paid;

    @SerializedName("partiallyDeclined")
    private boolean partiallyDeclined;

    @SerializedName("totalBookedGuests")
    private int totalBookedGuests;

    public void setDeclined(boolean declined) {
        this.declined = declined;
    }

    public boolean isDeclined() {
        return this.declined;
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

    public void setTotalBookedGuests(int totalBookedGuests) {
        this.totalBookedGuests = totalBookedGuests;
    }

    public int getTotalBookedGuests() {
        return this.totalBookedGuests;
    }

    public Cost getPaid() {
        return this.paid;
    }

    public void setPaid(Cost paid) {
        this.paid = paid;
    }
}
