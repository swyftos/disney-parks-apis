package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class U {
    static int a(int i) {
        return (i < 32 ? 4 : 2) * (i + 1);
    }

    static int b(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iA = V.a(obj);
        int i2 = iA & i;
        int iC = c(obj3, i2);
        if (iC != 0) {
            int i3 = ~i;
            int i4 = iA & i3;
            int i9 = -1;
            while (true) {
                int i10 = iC - 1;
                int i11 = iArr[i10];
                int i12 = i11 & i;
                if ((i11 & i3) != i4 || !C0362m.a(obj, objArr[i10]) || (objArr2 != null && !C0362m.a(obj2, objArr2[i10]))) {
                    if (i12 == 0) {
                        break;
                    }
                    i9 = i10;
                    iC = i12;
                } else {
                    if (i9 == -1) {
                        e(obj3, i2, i12);
                        return i10;
                    }
                    iArr[i9] = (iArr[i9] & i3) | (i12 & i);
                    return i10;
                }
            }
        }
        return -1;
    }

    static int c(Object obj, int i) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i] : ((int[]) obj)[i];
    }

    static Object d(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            if (i <= 256) {
                return new byte[i];
            }
            return i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i);
    }

    static void e(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
