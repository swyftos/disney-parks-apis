package K1;

/* JADX INFO: compiled from: TsUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class L {
    public static int a(byte[] bArr, int i5, int i6) {
        while (i5 < i6 && bArr[i5] != 71) {
            i5++;
        }
        return i5;
    }

    public static boolean b(byte[] bArr, int i5, int i6, int i7) {
        int i8 = 0;
        for (int i9 = -4; i9 <= 4; i9++) {
            int i10 = (i9 * 188) + i7;
            if (i10 < i5 || i10 >= i6 || bArr[i10] != 71) {
                i8 = 0;
            } else {
                i8++;
                if (i8 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long c(N0.v vVar, int i5, int i6) {
        vVar.U(i5);
        if (vVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iQ = vVar.q();
        if ((8388608 & iQ) != 0 || ((2096896 & iQ) >> 8) != i6 || (iQ & 32) == 0 || vVar.H() < 7 || vVar.a() < 7 || (vVar.H() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        vVar.l(bArr, 0, 6);
        return d(bArr);
    }

    private static long d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
