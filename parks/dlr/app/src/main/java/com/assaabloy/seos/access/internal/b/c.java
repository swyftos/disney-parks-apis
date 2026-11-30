package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.util.SeosException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    final byte[] b;
    final byte[] c;
    final byte[] d;
    final byte[] e;

    public c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        e("randomIfd", bArr);
        e("randomIcc", bArr2);
        e("keyIfd", bArr3);
        e("keyIcc", bArr4);
        this.d = Arrays.copyOf(bArr, bArr.length);
        this.e = Arrays.copyOf(bArr2, bArr2.length);
        this.c = Arrays.copyOf(bArr3, bArr3.length);
        this.b = Arrays.copyOf(bArr4, bArr4.length);
    }

    private static void e(String str, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" generated during authentication is empty");
            throw new SeosException(sb.toString());
        }
    }
}
