package com.allegion.core.enums;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public enum ProtocolBlockType {
    ENGAGE(1),
    SENSE(2),
    SAPPHIRE(3),
    SIG_AUTH(4),
    IOT_NATIVE(5);

    private final int value;

    ProtocolBlockType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
