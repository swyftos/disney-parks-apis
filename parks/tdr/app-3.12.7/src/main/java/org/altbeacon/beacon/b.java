package org.altbeacon.beacon;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: AltBeaconParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class b extends BeaconParser {
    public b() {
        this.f49701w = new int[]{280};
        s("m:2-3=beac,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25");
        this.f49700v = "altbeacon";
    }

    @Override // org.altbeacon.beacon.BeaconParser
    public c g(byte[] bArr, int i10, BluetoothDevice bluetoothDevice, long j10) {
        return h(bArr, i10, bluetoothDevice, j10, new a());
    }
}
