package org.altbeacon.bluetooth;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BleAdvertisement {
    private byte[] mBytes;
    private List<Pdu> mPdus;

    public BleAdvertisement(byte[] bArr) {
        this.mBytes = bArr;
        ArrayList<Pdu> arrayList = new ArrayList<>();
        parsePdus(0, bArr.length < 31 ? bArr.length : 31, arrayList);
        if (bArr.length > 31) {
            parsePdus(31, bArr.length, arrayList);
        }
        this.mPdus = arrayList;
    }

    private void parsePdus(int i, int i2, ArrayList<Pdu> arrayList) {
        do {
            Pdu pdu = Pdu.parse(this.mBytes, i);
            if (pdu != null) {
                i = i + pdu.getDeclaredLength() + 1;
                arrayList.add(pdu);
            }
            if (pdu == null) {
                return;
            }
        } while (i < i2);
    }

    public List<Pdu> getPdus() {
        return this.mPdus;
    }
}
