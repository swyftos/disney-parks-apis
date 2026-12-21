package com.go.disney.disneycruise.onboard.data.guest.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class UpdateGuestRequestBody {

    @SerializedName("guestId")
    private final long guestId;

    @SerializedName("nickname")
    private final String nickname;

    @SerializedName("voyageNumber")
    private final String voyageNumber;

    public UpdateGuestRequestBody(String voyageNumber, long guestId, String nickname) {
        this.voyageNumber = voyageNumber;
        this.guestId = guestId;
        this.nickname = nickname;
    }

    public String getVoyageNumber() {
        return this.voyageNumber;
    }

    public long getGuestId() {
        return this.guestId;
    }

    public String getNickname() {
        return this.nickname;
    }
}
