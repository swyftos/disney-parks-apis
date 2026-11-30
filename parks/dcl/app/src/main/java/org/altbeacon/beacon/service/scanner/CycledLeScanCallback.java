package org.altbeacon.beacon.service.scanner;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes7.dex */
public interface CycledLeScanCallback {
    void onCycleEnd();

    void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j);
}
