package l8;

import com.baidu.platform.comapi.bmsdk.BmLocated;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class v {

    public static class b {
        public int a;
        public long b;
        public int c;
    }

    public static class c {
        public final int a;
        public final int b;
        public final int c;
        public final byte[] d;

        private c(int i, int i2, int i3, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = bArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int a(int i) throws x5.w {
        if (i == 0) {
            return 768;
        }
        if (i == 1) {
            return BmLocated.HALF_TOP;
        }
        if (i == 2 || i == 3) {
            return 2048;
        }
        if (i == 4) {
            return 4096;
        }
        throw x5.w.e("Unsupported coreSbrFrameLengthIndex " + i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static double b(int i) throws x5.w {
        switch (i) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw x5.w.e("Unsupported sampling rate " + i);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int c(int i) throws x5.w {
        switch (i) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return 12000;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw x5.w.e("Unsupported sampling rate index " + i);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int d(int i) throws x5.w {
        if (i == 0 || i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                throw x5.w.e("Unsupported coreSbrFrameLengthIndex " + i);
            }
        }
        return i2;
    }

    public static boolean e(int i) {
        return (i & 16777215) == 12583333;
    }

    public static int f(z5.d0 d0Var) {
        if (!d0Var.g()) {
            return 0;
        }
        d0Var.r(2);
        return d0Var.h(13);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static boolean g(z5.d0 d0Var, b bVar) throws x5.w {
        d0Var.d();
        int iK = k(d0Var, 3, 8, 8);
        bVar.a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(d0Var, 2, 8, 32);
        bVar.b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw x5.w.e("Contains sub-stream with an invalid packet label " + bVar.b);
        }
        if (jL == 0) {
            int i = bVar.a;
            if (i == 1) {
                throw x5.w.a("Mpegh3daConfig packet with invalid packet label 0", (Throwable) null);
            }
            if (i == 2) {
                throw x5.w.a("Mpegh3daFrame packet with invalid packet label 0", (Throwable) null);
            }
            if (i == 17) {
                throw x5.w.a("AudioTruncation packet with invalid packet label 0", (Throwable) null);
            }
        }
        int iK2 = k(d0Var, 11, 24, 24);
        bVar.c = iK2;
        return iK2 != -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static c h(z5.d0 d0Var) throws x5.w {
        int iH = d0Var.h(8);
        int iH2 = d0Var.h(5);
        int iH3 = iH2 == 31 ? d0Var.h(24) : c(iH2);
        int iH4 = d0Var.h(3);
        int iA = a(iH4);
        int iD = d(iH4);
        d0Var.r(2);
        p(d0Var);
        m(d0Var, j(d0Var), iD);
        byte[] bArr = null;
        if (d0Var.g()) {
            int iK = k(d0Var, 2, 4, 8) + 1;
            for (int i = 0; i < iK; i++) {
                int iK2 = k(d0Var, 4, 8, 16);
                int iK3 = k(d0Var, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = d0Var.h(4) + 1;
                    d0Var.r(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i2 = 0; i2 < iH5; i2++) {
                        bArr2[i2] = (byte) d0Var.h(8);
                    }
                    bArr = bArr2;
                } else {
                    d0Var.r(iK3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(iH3);
        return new c(iH, (int) (((double) iH3) * dB), (int) (((double) iA) * dB), bArr3);
    }

    private static boolean i(z5.d0 d0Var) {
        d0Var.r(3);
        boolean zG = d0Var.g();
        if (zG) {
            d0Var.r(13);
        }
        return zG;
    }

    private static int j(z5.d0 d0Var) {
        int iH = d0Var.h(5);
        int iK = 0;
        for (int i = 0; i < iH + 1; i++) {
            int iH2 = d0Var.h(3);
            iK += k(d0Var, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && d0Var.g()) {
                p(d0Var);
            }
        }
        return iK;
    }

    private static int k(z5.d0 d0Var, int i, int i2, int i3) {
        com.google.common.base.p.d(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        lb0.d.a(lb0.d.a(i4, i5), 1 << i3);
        if (d0Var.b() < i) {
            return -1;
        }
        int iH = d0Var.h(i);
        if (iH != i4) {
            return iH;
        }
        if (d0Var.b() < i2) {
            return -1;
        }
        int iH2 = d0Var.h(i2);
        int i10 = iH + iH2;
        if (iH2 != i5) {
            return i10;
        }
        if (d0Var.b() < i3) {
            return -1;
        }
        return i10 + d0Var.h(i3);
    }

    private static long l(z5.d0 d0Var, int i, int i2, int i3) {
        com.google.common.base.p.d(Math.max(Math.max(i, i2), i3) <= 63);
        long j = (1 << i) - 1;
        long j2 = (1 << i2) - 1;
        lb0.e.a(lb0.e.a(j, j2), 1 << i3);
        if (d0Var.b() < i) {
            return -1L;
        }
        long j3 = d0Var.j(i);
        if (j3 != j) {
            return j3;
        }
        if (d0Var.b() < i2) {
            return -1L;
        }
        long j4 = d0Var.j(i2);
        long j5 = j3 + j4;
        if (j4 != j2) {
            return j5;
        }
        if (d0Var.b() < i3) {
            return -1L;
        }
        return j5 + d0Var.j(i3);
    }

    private static void m(z5.d0 d0Var, int i, int i2) {
        int iH;
        int iK = k(d0Var, 4, 8, 16) + 1;
        d0Var.q();
        for (int i3 = 0; i3 < iK; i3++) {
            int iH2 = d0Var.h(2);
            if (iH2 == 0) {
                i(d0Var);
                if (i2 > 0) {
                    o(d0Var);
                }
            } else if (iH2 == 1) {
                if (i(d0Var)) {
                    d0Var.q();
                }
                if (i2 > 0) {
                    o(d0Var);
                    iH = d0Var.h(2);
                } else {
                    iH = 0;
                }
                if (iH > 0) {
                    d0Var.r(6);
                    int iH3 = d0Var.h(2);
                    d0Var.r(4);
                    if (d0Var.g()) {
                        d0Var.r(5);
                    }
                    if (iH == 2 || iH == 3) {
                        d0Var.r(6);
                    }
                    if (iH3 == 2) {
                        d0Var.q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i - 1) / Math.log(2.0d))) + 1;
                int iH4 = d0Var.h(2);
                if (iH4 > 0 && d0Var.g()) {
                    d0Var.r(iFloor);
                }
                if (d0Var.g()) {
                    d0Var.r(iFloor);
                }
                if (i2 == 0 && iH4 == 0) {
                    d0Var.q();
                }
            } else if (iH2 == 3) {
                k(d0Var, 4, 8, 16);
                int iK2 = k(d0Var, 4, 8, 16);
                if (d0Var.g()) {
                    k(d0Var, 8, 16, 0);
                }
                d0Var.q();
                if (iK2 > 0) {
                    d0Var.r(iK2 * 8);
                }
            }
        }
    }

    private static void n(z5.d0 d0Var, int i) {
        int iH;
        boolean zG = d0Var.g();
        int i2 = zG ? 1 : 5;
        int i3 = zG ? 7 : 5;
        int i4 = zG ? 8 : 6;
        int i5 = 0;
        while (i5 < i) {
            if (d0Var.g()) {
                d0Var.r(7);
                iH = 0;
            } else {
                if (d0Var.h(2) == 3 && d0Var.h(i3) * i2 != 0) {
                    d0Var.q();
                }
                iH = d0Var.h(i4) * i2;
                if (iH != 0 && iH != 180) {
                    d0Var.q();
                }
                d0Var.q();
            }
            if (iH != 0 && iH != 180 && d0Var.g()) {
                i5++;
            }
            i5++;
        }
    }

    private static void o(z5.d0 d0Var) {
        d0Var.r(3);
        d0Var.r(8);
        boolean zG = d0Var.g();
        boolean zG2 = d0Var.g();
        if (zG) {
            d0Var.r(5);
        }
        if (zG2) {
            d0Var.r(6);
        }
    }

    private static void p(z5.d0 d0Var) {
        int iH = d0Var.h(2);
        if (iH == 0) {
            d0Var.r(6);
            return;
        }
        int iK = k(d0Var, 5, 8, 16) + 1;
        if (iH == 1) {
            d0Var.r(iK * 7);
        } else if (iH == 2) {
            n(d0Var, iK);
        }
    }
}
