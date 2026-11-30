package com.assaabloy.mobilekeys.api.ble.b.a.d.d;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    public final byte a;
    public byte[] b;

    public a(byte[] bArr) {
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
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.a != aVar.a) {
            return false;
        }
        return Arrays.equals(this.b, aVar.b);
    }

    public final int hashCode() {
        return (this.a * 31) + Arrays.hashCode(this.b);
    }

    public a(byte b) {
        this.a = b;
        this.b = null;
    }
}
