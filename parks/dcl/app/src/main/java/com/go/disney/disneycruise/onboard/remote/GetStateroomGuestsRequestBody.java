package com.go.disney.disneycruise.onboard.remote;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class GetStateroomGuestsRequestBody {

    @SerializedName("guestId")
    private final long guestId;

    @SerializedName("stateroom")
    private final long stateroom;

    @SerializedName("voyageNumber")
    private final String voyageNumber;

    public GetStateroomGuestsRequestBody(String voyageNumber, long stateroom, long guestId) {
        this.voyageNumber = voyageNumber;
        this.stateroom = stateroom;
        this.guestId = guestId;
    }

    public String getVoyageNumber() {
        return this.voyageNumber;
    }

    public long getStateroom() {
        return this.stateroom;
    }

    public long getGuestId() {
        return this.guestId;
    }
}
