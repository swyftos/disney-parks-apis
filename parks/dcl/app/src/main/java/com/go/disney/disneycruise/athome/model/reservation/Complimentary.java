package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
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
