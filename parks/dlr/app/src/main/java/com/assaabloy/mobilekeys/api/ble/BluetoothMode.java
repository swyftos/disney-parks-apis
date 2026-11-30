package com.assaabloy.mobilekeys.api.ble;

import com.assaabloy.mobilekeys.common.annotation.Experimental;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Experimental("Expected to change when aligned with iOS")
public enum BluetoothMode {
    CENTRAL(true, false),
    PERIPHERAL(false, true),
    DUAL(true, true);

    public final boolean central;
    public final boolean peripheral;

    BluetoothMode(boolean z, boolean z2) {
        this.central = z;
        this.peripheral = z2;
    }
}
