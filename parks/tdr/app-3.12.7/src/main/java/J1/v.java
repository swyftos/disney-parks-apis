package J1;

import M0.C1466a;
import androidx.media3.common.ParserException;

/* JADX INFO: compiled from: MpeghUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class v {

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4160c;
    }

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f4164d;

        private c(int i10, int i11, int i12, byte[] bArr) {
            this.f4161a = i10;
            this.f4162b = i11;
            this.f4163c = i12;
            this.f4164d = bArr;
        }
    }

    private static int a(int i10) throws ParserException {
        if (i10 == 0) {
            return 768;
        }
        if (i10 == 1) {
            return 1024;
        }
        if (i10 == 2 || i10 == 3) {
            return 2048;
        }
        if (i10 == 4) {
            return 4096;
        }
        throw ParserException.c("Unsupported coreSbrFrameLengthIndex " + i10);
    }

    private static double b(int i10) throws ParserException {
        switch (i10) {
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
                throw ParserException.c("Unsupported sampling rate " + i10);
        }
    }

    private static int c(int i10) throws ParserException {
        switch (i10) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 24000;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 22050;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                throw ParserException.c("Unsupported sampling rate index " + i10);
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

    private static int d(int i10) throws ParserException {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                if (i10 == 4) {
                    return 1;
                }
                throw ParserException.c("Unsupported coreSbrFrameLengthIndex " + i10);
            }
        }
        return i11;
    }

    public static boolean e(int i10) {
        return (i10 & 16777215) == 12583333;
    }

    public static int f(M0.u uVar) {
        if (!uVar.g()) {
            return 0;
        }
        uVar.r(2);
        return uVar.h(13);
    }

    public static boolean g(M0.u uVar, b bVar) throws ParserException {
        uVar.d();
        int iK = k(uVar, 3, 8, 8);
        bVar.f4158a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(uVar, 2, 8, 32);
        bVar.f4159b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw ParserException.c("Contains sub-stream with an invalid packet label " + bVar.f4159b);
        }
        if (jL == 0) {
            int i10 = bVar.f4158a;
            if (i10 == 1) {
                throw ParserException.a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw ParserException.a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw ParserException.a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iK2 = k(uVar, 11, 24, 24);
        bVar.f4160c = iK2;
        return iK2 != -1;
    }

    public static c h(M0.u uVar) throws ParserException {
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
            for (int i10 = 0; i10 < iK; i10++) {
                int iK2 = k(uVar, 4, 8, 16);
                int iK3 = k(uVar, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = uVar.h(4) + 1;
                    uVar.r(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i11 = 0; i11 < iH5; i11++) {
                        bArr2[i11] = (byte) uVar.h(8);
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

    private static boolean i(M0.u uVar) {
        uVar.r(3);
        boolean zG = uVar.g();
        if (zG) {
            uVar.r(13);
        }
        return zG;
    }

    private static int j(M0.u uVar) {
        int iH = uVar.h(5);
        int iK = 0;
        for (int i10 = 0; i10 < iH + 1; i10++) {
            int iH2 = uVar.h(3);
            iK += k(uVar, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && uVar.g()) {
                p(uVar);
            }
        }
        return iK;
    }

    private static int k(M0.u uVar, int i10, int i11, int i12) {
        C1466a.a(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        p293w5.c.a(p293w5.c.a(i13, i14), 1 << i12);
        if (uVar.b() < i10) {
            return -1;
        }
        int iH = uVar.h(i10);
        if (iH != i13) {
            return iH;
        }
        if (uVar.b() < i11) {
            return -1;
        }
        int iH2 = uVar.h(i11);
        int i15 = iH + iH2;
        if (iH2 != i14) {
            return i15;
        }
        if (uVar.b() < i12) {
            return -1;
        }
        return i15 + uVar.h(i12);
    }

    private static long l(M0.u uVar, int i10, int i11, int i12) {
        C1466a.a(Math.max(Math.max(i10, i11), i12) <= 63);
        long j10 = (1 << i10) - 1;
        long j11 = (1 << i11) - 1;
        p293w5.d.a(p293w5.d.a(j10, j11), 1 << i12);
        if (uVar.b() < i10) {
            return -1L;
        }
        long j12 = uVar.j(i10);
        if (j12 != j10) {
            return j12;
        }
        if (uVar.b() < i11) {
            return -1L;
        }
        long j13 = uVar.j(i11);
        long j14 = j12 + j13;
        if (j13 != j11) {
            return j14;
        }
        if (uVar.b() < i12) {
            return -1L;
        }
        return j14 + uVar.j(i12);
    }

    private static void m(M0.u uVar, int i10, int i11) {
        int iH;
        int iK = k(uVar, 4, 8, 16) + 1;
        uVar.q();
        for (int i12 = 0; i12 < iK; i12++) {
            int iH2 = uVar.h(2);
            if (iH2 == 0) {
                i(uVar);
                if (i11 > 0) {
                    o(uVar);
                }
            } else if (iH2 == 1) {
                if (i(uVar)) {
                    uVar.q();
                }
                if (i11 > 0) {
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
                int iFloor = ((int) Math.floor(Math.log(i10 - 1) / Math.log(2.0d))) + 1;
                int iH4 = uVar.h(2);
                if (iH4 > 0 && uVar.g()) {
                    uVar.r(iFloor);
                }
                if (uVar.g()) {
                    uVar.r(iFloor);
                }
                if (i11 == 0 && iH4 == 0) {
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

    private static void n(M0.u uVar, int i10) {
        int iH;
        boolean zG = uVar.g();
        int i11 = zG ? 1 : 5;
        int i12 = zG ? 7 : 5;
        int i13 = zG ? 8 : 6;
        int i14 = 0;
        while (i14 < i10) {
            if (uVar.g()) {
                uVar.r(7);
                iH = 0;
            } else {
                if (uVar.h(2) == 3 && uVar.h(i12) * i11 != 0) {
                    uVar.q();
                }
                iH = uVar.h(i13) * i11;
                if (iH != 0 && iH != 180) {
                    uVar.q();
                }
                uVar.q();
            }
            if (iH != 0 && iH != 180 && uVar.g()) {
                i14++;
            }
            i14++;
        }
    }

    private static void o(M0.u uVar) {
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

    private static void p(M0.u uVar) {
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
