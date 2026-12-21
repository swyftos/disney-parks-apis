package com.go.disney.disneycruise.onboard.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
