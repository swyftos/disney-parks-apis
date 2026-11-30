package com.assaabloy.mobilekeys.api.ble.b.c.d;

import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.util.SparseArray;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.ScanMode;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface d {
    BluetoothMode bluetoothMode();

    SparseArray<byte[]> defaultAdvertisementVendorData();

    Map<Integer, UuidPair> lockServiceCodeUuids();

    RssiSensitivity rssiSensitivity();

    long scanCleanupInterval();

    ScanFilter.Builder scanFilterBuilder();

    ScanMode scanMode();

    ScanSettings scanSettings();

    long scanTimeout();
}
