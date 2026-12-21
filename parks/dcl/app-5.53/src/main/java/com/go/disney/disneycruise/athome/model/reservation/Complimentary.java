package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Complimentary implements Serializable {

    @SerializedName("totalBookedGuests")
    private int totalBookedGuests;

    public int getTotalBookedGuests() {
        return this.totalBookedGuests;
    }

    public void setTotalBookedGuests(int totalBookedGuests) {
        this.totalBookedGuests = totalBookedGuests;
    }
}
