package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
