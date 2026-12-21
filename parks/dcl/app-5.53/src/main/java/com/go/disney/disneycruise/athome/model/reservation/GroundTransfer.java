package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
