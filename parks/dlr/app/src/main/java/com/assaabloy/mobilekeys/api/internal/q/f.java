package com.assaabloy.mobilekeys.api.internal.q;

import android.os.Process;
import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class f {
    private static int b = 0;
    private static int e = 1;
    private byte[] a;
    private byte[][] c;

    f(byte[][] bArr, byte[] bArr2) {
        this.c = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 0, 0);
        this.a = new byte[0];
        this.c = ArrayUtils.copy(bArr);
        this.a = ArrayUtils.copy(bArr2);
    }

    final byte[] a() {
        Process.getStartUptimeMillis();
        System.identityHashCode(this);
        byte[] bArrCopy = ArrayUtils.copy(this.a);
        int i = b;
        e = ((i ^ 53) + ((i & 53) << 1)) % 128;
        return bArrCopy;
    }

    final boolean b() {
        int i = b;
        e = (i + 103) % 128;
        byte[] bArr = this.a;
        if (bArr != null) {
            int i2 = ((i ^ 23) + ((i & 23) << 1)) % 128;
            e = i2;
            if (bArr.length > 0) {
                b = (i2 + 85) % 128;
                return true;
            }
        }
        e = ((i & 117) + (i | 117)) % 128;
        return false;
    }

    final byte[][] d() {
        byte[][] bArrCopy;
        int i = e + 29;
        b = i % 128;
        int i2 = i % 2;
        byte[][] bArr = this.c;
        if (i2 != 0) {
            bArrCopy = ArrayUtils.copy(bArr);
            int i3 = 82 / 0;
        } else {
            bArrCopy = ArrayUtils.copy(bArr);
        }
        int i4 = e + 119;
        b = i4 % 128;
        if (i4 % 2 == 0) {
            return bArrCopy;
        }
        throw null;
    }
}
