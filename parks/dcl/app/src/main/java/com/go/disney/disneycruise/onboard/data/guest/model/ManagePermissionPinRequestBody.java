package com.go.disney.disneycruise.onboard.data.guest.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class ManagePermissionPinRequestBody {

    @SerializedName("pinGuestId")
    private final String pinGuestId;

    @SerializedName("primaryGuestId")
    private final long primaryGuestId;

    @SerializedName("voyageNumber")
    private final String voyageNumber;

    public ManagePermissionPinRequestBody(String voyageNumber, long primaryGuestId, String pinGuestId) {
        this.voyageNumber = voyageNumber;
        this.primaryGuestId = primaryGuestId;
        this.pinGuestId = pinGuestId;
    }

    public String getVoyageNumber() {
        return this.voyageNumber;
    }

    public long getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    public String getPinGuestId() {
        return this.pinGuestId;
    }
}
