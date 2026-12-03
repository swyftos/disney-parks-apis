package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;

/* JADX INFO: compiled from: MpeghUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class v {

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2605c;
    }

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f2609d;

        private c(int i5, int i6, int i7, byte[] bArr) {
            this.f2606a = i5;
            this.f2607b = i6;
            this.f2608c = i7;
            this.f2609d = bArr;
        }
    }

    private static int a(int i5) throws ParserException {
        if (i5 == 0) {
            return 768;
        }
        if (i5 == 1) {
            return 1024;
        }
        if (i5 == 2 || i5 == 3) {
            return 2048;
        }
        if (i5 == 4) {
            return 4096;
        }
        throw ParserException.c("Unsupported coreSbrFrameLengthIndex " + i5);
    }

    private static double b(int i5) throws ParserException {
        switch (i5) {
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
                throw ParserException.c("Unsupported sampling rate " + i5);
        }
    }

    private static int c(int i5) throws ParserException {
        switch (i5) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 24000;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 22050;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                throw ParserException.c("Unsupported sampling rate index " + i5);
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

    private static int d(int i5) throws ParserException {
        if (i5 == 0 || i5 == 1) {
            return 0;
        }
        int i6 = 2;
        if (i5 != 2) {
            i6 = 3;
            if (i5 != 3) {
                if (i5 == 4) {
                    return 1;
                }
                throw ParserException.c("Unsupported coreSbrFrameLengthIndex " + i5);
            }
        }
        return i6;
    }

    public static boolean e(int i5) {
        return (i5 & 16777215) == 12583333;
    }

    public static int f(N0.u uVar) {
        if (!uVar.g()) {
            return 0;
        }
        uVar.r(2);
        return uVar.h(13);
    }

    public static boolean g(N0.u uVar, b bVar) throws ParserException {
        uVar.d();
        int iK = k(uVar, 3, 8, 8);
        bVar.f2603a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(uVar, 2, 8, 32);
        bVar.f2604b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw ParserException.c("Contains sub-stream with an invalid packet label " + bVar.f2604b);
        }
        if (jL == 0) {
            int i5 = bVar.f2603a;
            if (i5 == 1) {
                throw ParserException.a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i5 == 2) {
                throw ParserException.a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i5 == 17) {
                throw ParserException.a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iK2 = k(uVar, 11, 24, 24);
        bVar.f2605c = iK2;
        return iK2 != -1;
    }

    public static c h(N0.u uVar) throws ParserException {
        int iH = uVar.h(8);
        int iH2 = uVar.h(5);
        int iH3 = iH2 == 31 ? uVar.h(24) : c(iH2);
        int iH4 = uVar.h(3);
        int iA = a(iH4);
        int iD = d(iH4);
        uVar.r(2);
        p(uVar);
        m(uVar, j(uVar), iD);
        byte[] bArr = null;
        if (uVar.g()) {
            int iK = k(uVar, 2, 4, 8) + 1;
            for (int i5 = 0; i5 < iK; i5++) {
                int iK2 = k(uVar, 4, 8, 16);
                int iK3 = k(uVar, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = uVar.h(4) + 1;
                    uVar.r(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i6 = 0; i6 < iH5; i6++) {
                        bArr2[i6] = (byte) uVar.h(8);
                    }
                    bArr = bArr2;
                } else {
                    uVar.r(iK3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(iH3);
        return new c(iH, (int) (((double) iH3) * dB), (int) (((double) iA) * dB), bArr3);
    }

    private static boolean i(N0.u uVar) {
        uVar.r(3);
        boolean zG = uVar.g();
        if (zG) {
            uVar.r(13);
        }
        return zG;
    }

    private static int j(N0.u uVar) {
        int iH = uVar.h(5);
        int iK = 0;
        for (int i5 = 0; i5 < iH + 1; i5++) {
            int iH2 = uVar.h(3);
            iK += k(uVar, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && uVar.g()) {
                p(uVar);
            }
        }
        return iK;
    }

    private static int k(N0.u uVar, int i5, int i6, int i7) {
        C0574a.a(Math.max(Math.max(i5, i6), i7) <= 31);
        int i8 = (1 << i5) - 1;
        int i9 = (1 << i6) - 1;
        x5.c.a(x5.c.a(i8, i9), 1 << i7);
        if (uVar.b() < i5) {
            return -1;
        }
        int iH = uVar.h(i5);
        if (iH != i8) {
            return iH;
        }
        if (uVar.b() < i6) {
            return -1;
        }
        int iH2 = uVar.h(i6);
        int i10 = iH + iH2;
        if (iH2 != i9) {
            return i10;
        }
        if (uVar.b() < i7) {
            return -1;
        }
        return i10 + uVar.h(i7);
    }

    private static long l(N0.u uVar, int i5, int i6, int i7) {
        C0574a.a(Math.max(Math.max(i5, i6), i7) <= 63);
        long j5 = (1 << i5) - 1;
        long j6 = (1 << i6) - 1;
        x5.d.a(x5.d.a(j5, j6), 1 << i7);
        if (uVar.b() < i5) {
            return -1L;
        }
        long j7 = uVar.j(i5);
        if (j7 != j5) {
            return j7;
        }
        if (uVar.b() < i6) {
            return -1L;
        }
        long j8 = uVar.j(i6);
        long j9 = j7 + j8;
        if (j8 != j6) {
            return j9;
        }
        if (uVar.b() < i7) {
            return -1L;
        }
        return j9 + uVar.j(i7);
    }

    private static void m(N0.u uVar, int i5, int i6) {
        int iH;
        int iK = k(uVar, 4, 8, 16) + 1;
        uVar.q();
        for (int i7 = 0; i7 < iK; i7++) {
            int iH2 = uVar.h(2);
            if (iH2 == 0) {
                i(uVar);
                if (i6 > 0) {
                    o(uVar);
                }
            } else if (iH2 == 1) {
                if (i(uVar)) {
                    uVar.q();
                }
                if (i6 > 0) {
                    o(uVar);
                    iH = uVar.h(2);
                } else {
                    iH = 0;
                }
                if (iH > 0) {
                    uVar.r(6);
                    int iH3 = uVar.h(2);
                    uVar.r(4);
                    if (uVar.g()) {
                        uVar.r(5);
                    }
                    if (iH == 2 || iH == 3) {
                        uVar.r(6);
                    }
                    if (iH3 == 2) {
                        uVar.q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i5 - 1) / Math.log(2.0d))) + 1;
                int iH4 = uVar.h(2);
                if (iH4 > 0 && uVar.g()) {
                    uVar.r(iFloor);
                }
                if (uVar.g()) {
                    uVar.r(iFloor);
                }
                if (i6 == 0 && iH4 == 0) {
                    uVar.q();
                }
            } else if (iH2 == 3) {
                k(uVar, 4, 8, 16);
                int iK2 = k(uVar, 4, 8, 16);
                if (uVar.g()) {
                    k(uVar, 8, 16, 0);
                }
                uVar.q();
                if (iK2 > 0) {
                    uVar.r(iK2 * 8);
                }
            }
        }
    }

    private static void n(N0.u uVar, int i5) {
        int iH;
        boolean zG = uVar.g();
        int i6 = zG ? 1 : 5;
        int i7 = zG ? 7 : 5;
        int i8 = zG ? 8 : 6;
        int i9 = 0;
        while (i9 < i5) {
            if (uVar.g()) {
                uVar.r(7);
                iH = 0;
            } else {
                if (uVar.h(2) == 3 && uVar.h(i7) * i6 != 0) {
                    uVar.q();
                }
                iH = uVar.h(i8) * i6;
                if (iH != 0 && iH != 180) {
                    uVar.q();
                }
                uVar.q();
            }
            if (iH != 0 && iH != 180 && uVar.g()) {
                i9++;
            }
            i9++;
        }
    }

    private static void o(N0.u uVar) {
        uVar.r(3);
        uVar.r(8);
        boolean zG = uVar.g();
        boolean zG2 = uVar.g();
        if (zG) {
            uVar.r(5);
        }
        if (zG2) {
            uVar.r(6);
        }
    }

    private static void p(N0.u uVar) {
        int iH = uVar.h(2);
        if (iH == 0) {
            uVar.r(6);
            return;
        }
        int iK = k(uVar, 5, 8, 16) + 1;
        if (iH == 1) {
            uVar.r(iK * 7);
        } else if (iH == 2) {
            n(uVar, iK);
        }
    }
}
