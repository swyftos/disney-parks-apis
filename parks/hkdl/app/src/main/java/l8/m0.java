package l8;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m0 {
    public static int a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static boolean b(byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        for (int i5 = -4; i5 <= 4; i5++) {
            int i10 = (i5 * 188) + i3;
            if (i10 < i || i10 >= i2 || bArr[i10] != 71) {
                i4 = 0;
            } else {
                i4++;
                if (i4 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long c(z5.e0 e0Var, int i, int i2) {
        e0Var.f0(i);
        if (e0Var.a() < 5) {
            return -9223372036854775807L;
        }
        int iZ = e0Var.z();
        if ((8388608 & iZ) != 0 || ((2096896 & iZ) >> 8) != i2 || (iZ & 32) == 0 || e0Var.Q() < 7 || e0Var.a() < 7 || (e0Var.Q() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        e0Var.u(bArr, 0, 6);
        return d(bArr);
    }

    private static long d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
