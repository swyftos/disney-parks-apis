package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum RssiSensitivity {
    LOW(-6),
    NORMAL(0),
    HIGH(6);

    private final int value;

    RssiSensitivity(int i) {
        this.value = i;
    }

    public final int value() {
        return this.value;
    }
}
