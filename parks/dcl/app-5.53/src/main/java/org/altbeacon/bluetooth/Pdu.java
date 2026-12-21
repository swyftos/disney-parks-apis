package org.altbeacon.bluetooth;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Pdu {
    private byte[] mBytes;
    private int mDeclaredLength;
    private int mEndIndex;
    private int mStartIndex;
    private byte mType;

    @TargetApi(9)
    public static Pdu parse(byte[] bArr, int i) {
        int i2;
        if (bArr.length - i < 2 || (i2 = bArr[i]) <= 0) {
            return null;
        }
        byte b = bArr[i + 1];
        int i3 = i + 2;
        if (i3 >= bArr.length) {
            return null;
        }
        Pdu pdu = new Pdu();
        int i4 = i + i2;
        pdu.mEndIndex = i4;
        if (i4 >= bArr.length) {
            pdu.mEndIndex = bArr.length - 1;
        }
        pdu.mType = b;
        pdu.mDeclaredLength = i2;
        pdu.mStartIndex = i3;
        pdu.mBytes = bArr;
        return pdu;
    }

    public byte getType() {
        return this.mType;
    }

    public int getDeclaredLength() {
        return this.mDeclaredLength;
    }

    public int getStartIndex() {
        return this.mStartIndex;
    }

    public int getEndIndex() {
        return this.mEndIndex;
    }
}
