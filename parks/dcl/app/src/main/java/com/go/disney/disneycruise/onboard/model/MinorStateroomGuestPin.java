package com.go.disney.disneycruise.onboard.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class MinorStateroomGuestPin {

    @SerializedName("pin")
    private final int pin;

    @SerializedName("pinGuestId")
    private final long pinGuestId;

    public MinorStateroomGuestPin(long pinGuestId, int pin) {
        this.pinGuestId = pinGuestId;
        this.pin = pin;
    }

    public long getPinGuestId() {
        return this.pinGuestId;
    }

    public int getPin() {
        return this.pin;
    }
}
