package p023e1;

import K0.m;
import K0.r;
import N0.G;
import N0.u;
import androidx.media3.common.ParserException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: e1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DtsUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1160o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f17148a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f17149b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f17150c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f17151d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f17152e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f17153f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f17154g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f17155h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f17156i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: e1.o$b */
    /* JADX INFO: compiled from: DtsUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f17157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f17161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f17162f;

        private b(String str, int i5, int i6, int i7, long j5, int i8) {
            this.f17157a = str;
            this.f17159c = i5;
            this.f17158b = i6;
            this.f17160d = i7;
            this.f17161e = j5;
            this.f17162f = i8;
        }
    }

    private static void a(byte[] bArr, int i5) throws ParserException {
        int i6 = i5 - 2;
        if (((bArr[i5 - 1] & 255) | ((bArr[i6] << 8) & 65535)) != G.u(bArr, 0, i6, 65535)) {
            throw ParserException.a("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int b(byte[] bArr) {
        int i5;
        byte b5;
        int i6;
        int i7;
        byte b6;
        boolean z4 = false;
        byte b7 = bArr[0];
        if (b7 != -2) {
            if (b7 == -1) {
                i7 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b6 = bArr[9];
            } else if (b7 != 31) {
                i5 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b5 = bArr[7];
            } else {
                i7 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b6 = bArr[8];
            }
            i6 = (((b6 & 60) >> 2) | i7) + 1;
            z4 = true;
            if (z4) {
                return (i6 * 16) / 14;
            }
            return i6;
        }
        i5 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b5 = bArr[6];
        i6 = (((b5 & 240) >> 4) | i5) + 1;
        if (z4) {
            return (i6 * 16) / 14;
        }
        return i6;
    }

    public static int c(int i5) {
        if (i5 == 2147385345 || i5 == -25230976 || i5 == 536864768 || i5 == -14745368) {
            return 1;
        }
        if (i5 == 1683496997 || i5 == 622876772) {
            return 2;
        }
        if (i5 == 1078008818 || i5 == -233094848) {
            return 3;
        }
        return (i5 == 1908687592 || i5 == -398277519) ? 4 : 0;
    }

    private static u d(byte[] bArr) {
        byte b5 = bArr[0];
        if (b5 == 127 || b5 == 100 || b5 == 64 || b5 == 113) {
            return new u(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (e(bArrCopyOf)) {
            for (int i5 = 0; i5 < bArrCopyOf.length - 1; i5 += 2) {
                byte b6 = bArrCopyOf[i5];
                int i6 = i5 + 1;
                bArrCopyOf[i5] = bArrCopyOf[i6];
                bArrCopyOf[i6] = b6;
            }
        }
        u uVar = new u(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            u uVar2 = new u(bArrCopyOf);
            while (uVar2.b() >= 16) {
                uVar2.r(2);
                uVar.f(uVar2.h(14), 14);
            }
        }
        uVar.n(bArrCopyOf);
        return uVar;
    }

    private static boolean e(byte[] bArr) {
        byte b5 = bArr[0];
        return b5 == -2 || b5 == -1 || b5 == 37 || b5 == -14 || b5 == -24;
    }

    public static int f(ByteBuffer byteBuffer) {
        int i5;
        byte b5;
        int i6;
        byte b6;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b7 = byteBuffer.get(iPosition);
        if (b7 != -2) {
            if (b7 == -1) {
                i5 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b6 = byteBuffer.get(iPosition + 7);
            } else if (b7 != 31) {
                i5 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b5 = byteBuffer.get(iPosition + 5);
            } else {
                i5 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b6 = byteBuffer.get(iPosition + 6);
            }
            i6 = b6 & 60;
            return (((i6 >> 2) | i5) + 1) * 32;
        }
        i5 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b5 = byteBuffer.get(iPosition + 4);
        i6 = b5 & 252;
        return (((i6 >> 2) | i5) + 1) * 32;
    }

    public static int g(byte[] bArr) {
        int i5;
        byte b5;
        int i6;
        byte b6;
        byte b7 = bArr[0];
        if (b7 != -2) {
            if (b7 == -1) {
                i5 = (bArr[4] & 7) << 4;
                b6 = bArr[7];
            } else if (b7 != 31) {
                i5 = (bArr[4] & 1) << 6;
                b5 = bArr[5];
            } else {
                i5 = (bArr[5] & 7) << 4;
                b6 = bArr[6];
            }
            i6 = b6 & 60;
            return (((i6 >> 2) | i5) + 1) * 32;
        }
        i5 = (bArr[5] & 1) << 6;
        b5 = bArr[4];
        i6 = b5 & 252;
        return (((i6 >> 2) | i5) + 1) * 32;
    }

    public static r h(byte[] bArr, String str, String str2, int i5, m mVar) {
        u uVarD = d(bArr);
        uVarD.r(60);
        int i6 = f17148a[uVarD.h(6)];
        int i7 = f17149b[uVarD.h(4)];
        int iH = uVarD.h(5);
        int[] iArr = f17150c;
        int i8 = iH >= iArr.length ? -1 : (iArr[iH] * 1000) / 2;
        uVarD.r(10);
        return new r.b().a0(str).o0("audio/vnd.dts").M(i8).N(i6 + (uVarD.h(2) > 0 ? 1 : 0)).p0(i7).U(mVar).e0(str2).m0(i5).K();
    }

    public static b i(byte[] bArr) throws ParserException {
        int i5;
        int i6;
        int iH;
        int i7;
        long jU0;
        int i8;
        u uVarD = d(bArr);
        uVarD.r(40);
        int iH2 = uVarD.h(2);
        if (uVarD.g()) {
            i5 = 20;
            i6 = 12;
        } else {
            i5 = 16;
            i6 = 8;
        }
        uVarD.r(i6);
        int iH3 = uVarD.h(i5) + 1;
        boolean zG = uVarD.g();
        int iH4 = -1;
        int i9 = 0;
        if (zG) {
            iH = uVarD.h(2);
            int iH5 = (uVarD.h(3) + 1) * 512;
            if (uVarD.g()) {
                uVarD.r(36);
            }
            int iH6 = uVarD.h(3) + 1;
            int iH7 = uVarD.h(3) + 1;
            if (iH6 != 1 || iH7 != 1) {
                throw ParserException.c("Multiple audio presentations or assets not supported");
            }
            int i10 = iH2 + 1;
            int iH8 = uVarD.h(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                if (((iH8 >> i11) & 1) == 1) {
                    uVarD.r(8);
                }
            }
            if (uVarD.g()) {
                uVarD.r(2);
                int iH9 = (uVarD.h(2) + 1) << 2;
                int iH10 = uVarD.h(2) + 1;
                while (i9 < iH10) {
                    uVarD.r(iH9);
                    i9++;
                }
            }
            i9 = iH5;
        } else {
            iH = -1;
        }
        uVarD.r(i5);
        uVarD.r(12);
        if (zG) {
            if (uVarD.g()) {
                uVarD.r(4);
            }
            if (uVarD.g()) {
                uVarD.r(24);
            }
            if (uVarD.g()) {
                uVarD.s(uVarD.h(10) + 1);
            }
            uVarD.r(5);
            i7 = f17151d[uVarD.h(4)];
            iH4 = uVarD.h(8) + 1;
        } else {
            i7 = -2147483647;
        }
        int i12 = i7;
        if (zG) {
            if (iH == 0) {
                i8 = 32000;
            } else if (iH == 1) {
                i8 = 44100;
            } else {
                if (iH != 2) {
                    throw ParserException.a("Unsupported reference clock code in DTS HD header: " + iH, null);
                }
                i8 = 48000;
            }
            jU0 = G.U0(i9, 1000000L, i8);
        } else {
            jU0 = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", iH4, i12, iH3, jU0, 0);
    }

    public static int j(byte[] bArr) {
        u uVarD = d(bArr);
        uVarD.r(42);
        return uVarD.h(uVarD.g() ? 12 : 8) + 1;
    }

    public static b k(byte[] bArr, AtomicInteger atomicInteger) throws ParserException {
        int iH;
        long jU0;
        AtomicInteger atomicInteger2;
        int i5;
        int i6;
        u uVarD = d(bArr);
        int i7 = uVarD.h(32) == 1078008818 ? 1 : 0;
        int iM = m(uVarD, f17152e, true) + 1;
        if (i7 == 0) {
            iH = -2147483647;
            jU0 = -9223372036854775807L;
        } else {
            if (!uVarD.g()) {
                throw ParserException.c("Only supports full channel mask-based audio presentation");
            }
            a(bArr, iM);
            int iH2 = uVarD.h(2);
            if (iH2 == 0) {
                i5 = 512;
            } else if (iH2 == 1) {
                i5 = 480;
            } else {
                if (iH2 != 2) {
                    throw ParserException.a("Unsupported base duration index in DTS UHD header: " + iH2, null);
                }
                i5 = 384;
            }
            int iH3 = i5 * (uVarD.h(3) + 1);
            int iH4 = uVarD.h(2);
            if (iH4 == 0) {
                i6 = 32000;
            } else if (iH4 == 1) {
                i6 = 44100;
            } else {
                if (iH4 != 2) {
                    throw ParserException.a("Unsupported clock rate index in DTS UHD header: " + iH4, null);
                }
                i6 = 48000;
            }
            if (uVarD.g()) {
                uVarD.r(36);
            }
            iH = (1 << uVarD.h(2)) * i6;
            jU0 = G.U0(iH3, 1000000L, i6);
        }
        int i8 = iH;
        long j5 = jU0;
        int iM2 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            iM2 += m(uVarD, f17153f, true);
        }
        if (i7 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(m(uVarD, f17154g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i8, iM + iM2 + (atomicInteger2.get() != 0 ? m(uVarD, f17155h, true) : 0), j5, 0);
    }

    public static int l(byte[] bArr) {
        u uVarD = d(bArr);
        uVarD.r(32);
        return m(uVarD, f17156i, true) + 1;
    }

    private static int m(u uVar, int[] iArr, boolean z4) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < 3 && uVar.g(); i7++) {
            i6++;
        }
        if (z4) {
            int i8 = 0;
            while (i5 < i6) {
                i8 += 1 << iArr[i5];
                i5++;
            }
            i5 = i8;
        }
        return i5 + uVar.h(iArr[i6]);
    }
}
