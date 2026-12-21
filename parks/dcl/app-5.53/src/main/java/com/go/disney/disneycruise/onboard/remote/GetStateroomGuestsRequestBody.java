package com.go.disney.disneycruise.onboard.remote;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
