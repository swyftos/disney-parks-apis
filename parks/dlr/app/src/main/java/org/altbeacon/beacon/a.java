package org.altbeacon.beacon;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class a extends b {
    public a() {
        this.w = new int[]{280};
        w("m:2-3=beac,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25");
        this.v = "altbeacon";
    }

    @Override // org.altbeacon.beacon.b
    public Beacon g(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j) {
        return h(bArr, i, bluetoothDevice, j, new AltBeacon());
    }
}
