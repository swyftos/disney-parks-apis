package p063v5;

import java.util.Arrays;
import p059u5.k;

/* JADX INFO: renamed from: v5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompactHashing.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1917k {
    static Object a(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            if (i <= 256) {
                return new byte[i];
            }
            return i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i);
    }

    static int b(int i, int i2) {
        return i & (~i2);
    }

    static int c(int i, int i2) {
        return i & i2;
    }

    static int d(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    static int e(int i) {
        return (i < 32 ? 4 : 2) * (i + 1);
    }

    static int f(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iC = C1923q.c(obj);
        int i2 = iC & i;
        int iH = h(obj3, i2);
        if (iH == 0) {
            return -1;
        }
        int iB = b(iC, i);
        int i3 = -1;
        while (true) {
            int i4 = iH - 1;
            int i9 = iArr[i4];
            if (b(i9, i) == iB && k.a(obj, objArr[i4]) && (objArr2 == null || k.a(obj2, objArr2[i4]))) {
                int iC2 = c(i9, i);
                if (i3 == -1) {
                    i(obj3, i2, iC2);
                    return i4;
                }
                iArr[i3] = d(iArr[i3], iC2, i);
                return i4;
            }
            int iC3 = c(i9, i);
            if (iC3 == 0) {
                return -1;
            }
            i3 = i4;
            iH = iC3;
        }
    }

    static void g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    static int h(Object obj, int i) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    static void i(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    static int j(int i) {
        return Math.max(4, C1923q.a(i + 1, 1.0d));
    }
}
