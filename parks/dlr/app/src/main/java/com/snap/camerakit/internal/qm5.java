package com.snap.camerakit.internal;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qm5 {
    public final String a;
    public final char[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean[] h;

    public qm5(String str, char[] cArr) {
        this.a = str;
        cArr.getClass();
        this.b = cArr;
        try {
            int iB = t02.b(cArr.length, RoundingMode.UNNECESSARY);
            this.d = iB;
            int iMin = Math.min(8, Integer.lowestOneBit(iB));
            try {
                this.e = 8 / iMin;
                this.f = iB / iMin;
                this.c = cArr.length - 1;
                byte[] bArr = new byte[n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER];
                Arrays.fill(bArr, (byte) -1);
                for (int i = 0; i < cArr.length; i++) {
                    char c = cArr[i];
                    if (!(c < 128)) {
                        throw new IllegalArgumentException(yv3.a("Non-ASCII character: %s", Character.valueOf(c)));
                    }
                    if (!(bArr[c] == -1)) {
                        throw new IllegalArgumentException(yv3.a("Duplicate character: %s", Character.valueOf(c)));
                    }
                    bArr[c] = (byte) i;
                }
                this.g = bArr;
                boolean[] zArr = new boolean[this.e];
                for (int i2 = 0; i2 < this.f; i2++) {
                    zArr[t02.a(i2 * 8, this.d, RoundingMode.CEILING)] = true;
                }
                this.h = zArr;
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Illegal alphabet ".concat(new String(cArr)), e);
            }
        } catch (ArithmeticException e2) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e2);
        }
    }

    public final int a(char c) throws g3 {
        if (c > 127) {
            throw new g3("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b = this.g[c];
        if (b != -1) {
            return b;
        }
        if (c <= ' ' || c == 127) {
            throw new g3("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        throw new g3("Unrecognized character: " + c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qm5) {
            return Arrays.equals(this.b, ((qm5) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b);
    }

    public final String toString() {
        return this.a;
    }
}
