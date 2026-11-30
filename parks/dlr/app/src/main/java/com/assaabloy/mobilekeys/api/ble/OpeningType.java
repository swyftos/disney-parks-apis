package com.assaabloy.mobilekeys.api.ble;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum OpeningType {
    PROXIMITY((byte) 1),
    MOTION((byte) 2),
    SEAMLESS((byte) 4),
    APPLICATION_SPECIFIC((byte) 8),
    PROXIMITY_ENHANCED((byte) 64);

    private final byte supportedBitMask;

    OpeningType(byte b) {
        this.supportedBitMask = b;
    }

    public static List<OpeningType> allTypesAsList() {
        return Arrays.asList(values());
    }

    public final byte supportedBitMask() {
        return this.supportedBitMask;
    }
}
