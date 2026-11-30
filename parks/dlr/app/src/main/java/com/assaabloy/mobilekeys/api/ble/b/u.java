package com.assaabloy.mobilekeys.api.ble.b;

import com.assaabloy.mobilekeys.api.ble.OpeningStatus;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class u {
    public final byte a;
    public final OpeningStatus b;
    final byte[] d;

    public u(byte[] bArr) {
        OpeningStatus openingStatus;
        int i = 0;
        this.a = (bArr == null || bArr.length <= 0) ? (byte) -1 : bArr[0];
        byte[] bArr2 = new byte[0];
        if (bArr != null && bArr.length > 1) {
            int length = bArr.length;
            byte[] bArr3 = new byte[length - 1];
            int i2 = 1;
            while (i2 < length) {
                bArr3[i] = bArr[i2];
                i2++;
                i++;
            }
            bArr2 = bArr3;
        }
        this.d = bArr2;
        switch (this.a) {
            case 1:
                openingStatus = OpeningStatus.SUCCESS;
                break;
            case 2:
                openingStatus = OpeningStatus.REJECTED;
                break;
            case 3:
                openingStatus = OpeningStatus.READER_ANTI_PASSBACK;
                break;
            case 4:
                openingStatus = OpeningStatus.TIMED_OUT;
                break;
            case 5:
                openingStatus = OpeningStatus.TIMED_OUT;
                break;
            case 6:
                openingStatus = OpeningStatus.TIMED_OUT;
                break;
            case 7:
                openingStatus = OpeningStatus.READER_FAILURE;
                break;
            default:
                openingStatus = OpeningStatus.READER_FAILURE;
                break;
        }
        this.b = openingStatus;
    }
}
