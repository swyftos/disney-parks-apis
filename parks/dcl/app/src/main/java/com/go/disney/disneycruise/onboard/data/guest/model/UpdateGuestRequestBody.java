package com.go.disney.disneycruise.onboard.data.guest.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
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
