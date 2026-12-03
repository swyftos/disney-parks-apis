package org.altbeacon.beacon;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: AltBeaconParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class b extends BeaconParser {
    public b() {
        this.w = new int[]{280};
        s("m:2-3=beac,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25");
        this.v = "altbeacon";
    }

    @Override // org.altbeacon.beacon.BeaconParser
    public c g(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j) {
        return h(bArr, i, bluetoothDevice, j, new a());
    }
}
