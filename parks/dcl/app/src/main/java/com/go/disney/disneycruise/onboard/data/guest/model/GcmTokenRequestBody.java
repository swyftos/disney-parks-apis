package com.go.disney.disneycruise.onboard.data.guest.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class GcmTokenRequestBody {
    private static final String ANDROID = "Android";

    @SerializedName("deviceToken")
    private final String deviceToken;

    @SerializedName("deviceType")
    private final String deviceType = ANDROID;

    @SerializedName("pnEnvironment")
    private final String pnEnvironment;

    public GcmTokenRequestBody(String deviceToken, String pnEnvironment) {
        this.deviceToken = deviceToken;
        this.pnEnvironment = pnEnvironment;
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getPnEnvironment() {
        return this.pnEnvironment;
    }
}
