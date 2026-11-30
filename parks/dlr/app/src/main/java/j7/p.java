package j7;

import androidx.media3.common.DrmInitData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class p {
    private static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] c = {64, 112, 128, 192, 224, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, RecyclerView.n.FLAG_MOVED, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT, 6144, 7680};
    private static final int[] d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    private static final int[] e = {5, 8, 10, 12};
    private static final int[] f = {6, 9, 12, 15};
    private static final int[] g = {2, 4, 6, 8};
    private static final int[] h = {9, 11, 13, 16};
    private static final int[] i = {5, 8, 10, 12};

    public static final class b {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final long e;
        public final int f;

        private b(String str, int i, int i2, int i3, long j, int i4) {
            this.a = str;
            this.c = i;
            this.b = i2;
            this.d = i3;
            this.e = j;
            this.f = i4;
        }
    }

    private static void a(byte[] bArr, int i2) throws e6.w {
        int i3 = i2 - 2;
        if (((bArr[i2 - 1] & 255) | ((bArr[i3] << 8) & 65535)) != h6.q0.u(bArr, 0, i3, 65535)) {
            throw e6.w.a("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int b(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & 60) >> 2) | i4) + 1;
            z = true;
            if (z) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (z) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    public static int c(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    private static h6.b0 d(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new h6.b0(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (e(bArrCopyOf)) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b3 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b3;
            }
        }
        h6.b0 b0Var = new h6.b0(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            h6.b0 b0Var2 = new h6.b0(bArrCopyOf);
            while (b0Var2.b() >= 16) {
                b0Var2.r(2);
                b0Var.f(b0Var2.h(14), 14);
            }
        }
        b0Var.n(bArrCopyOf);
        return b0Var;
    }

    private static boolean e(byte[] bArr) {
        byte b2 = bArr[0];
        return b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24;
    }

    public static boolean f(r rVar, int i2) throws IOException {
        h6.c0 c0Var = new h6.c0(i2);
        if (!rVar.peekFully(c0Var.f(), 0, i2, true)) {
            return false;
        }
        rVar.resetPeekPosition();
        if (c(c0Var.p()) != 1 || c0Var.a() < 10) {
            return false;
        }
        byte[] bArr = new byte[10];
        c0Var.u(bArr, 0, 10);
        c0Var.f0(0);
        int iB = b(bArr);
        if (iB > 0 && c0Var.a() >= iB + 4) {
            c0Var.g0(iB);
            if (c(c0Var.z()) == 2) {
                return true;
            }
        }
        return false;
    }

    public static int g(ByteBuffer byteBuffer) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        }
        int iPosition = byteBuffer.position();
        byte b4 = byteBuffer.get(iPosition);
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b3 = byteBuffer.get(iPosition + 7);
            } else if (b4 != 31) {
                i2 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b2 = byteBuffer.get(iPosition + 5);
            } else {
                i2 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b3 = byteBuffer.get(iPosition + 6);
            }
            i3 = b3 & 60;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b2 = byteBuffer.get(iPosition + 4);
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    public static int h(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (bArr[4] & 7) << 4;
                b3 = bArr[7];
            } else if (b4 != 31) {
                i2 = (bArr[4] & 1) << 6;
                b2 = bArr[5];
            } else {
                i2 = (bArr[5] & 7) << 4;
                b3 = bArr[6];
            }
            i3 = b3 & 60;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (bArr[5] & 1) << 6;
        b2 = bArr[4];
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    public static androidx.media3.common.a i(byte[] bArr, String str, String str2, int i2, String str3, DrmInitData drmInitData) {
        h6.b0 b0VarD = d(bArr);
        b0VarD.r(60);
        int i3 = a[b0VarD.h(6)];
        int i4 = b[b0VarD.h(4)];
        int iH = b0VarD.h(5);
        int[] iArr = c;
        int i5 = iH >= iArr.length ? -1 : (iArr[iH] * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT) / 2;
        b0VarD.r(10);
        return new androidx.media3.common.a.b().j0(str).W(str3).y0("audio/vnd.dts").S(i5).T(i3 + (b0VarD.h(2) > 0 ? 1 : 0)).z0(i4).c0(drmInitData).n0(str2).w0(i2).P();
    }

    public static b j(byte[] bArr) throws e6.w {
        int i2;
        int i3;
        int iH;
        int i4;
        long jJ1;
        int i5;
        h6.b0 b0VarD = d(bArr);
        b0VarD.r(40);
        int iH2 = b0VarD.h(2);
        if (b0VarD.g()) {
            i2 = 20;
            i3 = 12;
        } else {
            i2 = 16;
            i3 = 8;
        }
        b0VarD.r(i3);
        int iH3 = b0VarD.h(i2) + 1;
        boolean zG = b0VarD.g();
        int iH4 = -1;
        int i10 = 0;
        if (zG) {
            iH = b0VarD.h(2);
            int iH5 = (b0VarD.h(3) + 1) * 512;
            if (b0VarD.g()) {
                b0VarD.r(36);
            }
            int iH6 = b0VarD.h(3) + 1;
            int iH7 = b0VarD.h(3) + 1;
            if (iH6 != 1 || iH7 != 1) {
                throw e6.w.e("Multiple audio presentations or assets not supported");
            }
            int i11 = iH2 + 1;
            int iH8 = b0VarD.h(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                if (((iH8 >> i12) & 1) == 1) {
                    b0VarD.r(8);
                }
            }
            if (b0VarD.g()) {
                b0VarD.r(2);
                int iH9 = (b0VarD.h(2) + 1) << 2;
                int iH10 = b0VarD.h(2) + 1;
                while (i10 < iH10) {
                    b0VarD.r(iH9);
                    i10++;
                }
            }
            i10 = iH5;
        } else {
            iH = -1;
        }
        b0VarD.r(i2);
        b0VarD.r(12);
        if (zG) {
            if (b0VarD.g()) {
                b0VarD.r(4);
            }
            if (b0VarD.g()) {
                b0VarD.r(24);
            }
            if (b0VarD.g()) {
                b0VarD.s(b0VarD.h(10) + 1);
            }
            b0VarD.r(5);
            i4 = d[b0VarD.h(4)];
            iH4 = b0VarD.h(8) + 1;
        } else {
            i4 = -2147483647;
        }
        int i13 = i4;
        if (zG) {
            if (iH == 0) {
                i5 = 32000;
            } else if (iH == 1) {
                i5 = 44100;
            } else {
                if (iH != 2) {
                    throw e6.w.a("Unsupported reference clock code in DTS HD header: " + iH, null);
                }
                i5 = 48000;
            }
            jJ1 = h6.q0.j1(i10, 1000000L, i5);
        } else {
            jJ1 = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", iH4, i13, iH3, jJ1, 0);
    }

    public static int k(byte[] bArr) {
        h6.b0 b0VarD = d(bArr);
        b0VarD.r(42);
        return b0VarD.h(b0VarD.g() ? 12 : 8) + 1;
    }

    public static b l(byte[] bArr, AtomicInteger atomicInteger) throws e6.w {
        int iH;
        long jJ1;
        AtomicInteger atomicInteger2;
        int i2;
        int i3;
        h6.b0 b0VarD = d(bArr);
        int i4 = b0VarD.h(32) == 1078008818 ? 1 : 0;
        int iN = n(b0VarD, e, true) + 1;
        if (i4 == 0) {
            iH = -2147483647;
            jJ1 = -9223372036854775807L;
        } else {
            if (!b0VarD.g()) {
                throw e6.w.e("Only supports full channel mask-based audio presentation");
            }
            a(bArr, iN);
            int iH2 = b0VarD.h(2);
            if (iH2 == 0) {
                i2 = 512;
            } else if (iH2 == 1) {
                i2 = 480;
            } else {
                if (iH2 != 2) {
                    throw e6.w.a("Unsupported base duration index in DTS UHD header: " + iH2, null);
                }
                i2 = 384;
            }
            int iH3 = i2 * (b0VarD.h(3) + 1);
            int iH4 = b0VarD.h(2);
            if (iH4 == 0) {
                i3 = 32000;
            } else if (iH4 == 1) {
                i3 = 44100;
            } else {
                if (iH4 != 2) {
                    throw e6.w.a("Unsupported clock rate index in DTS UHD header: " + iH4, null);
                }
                i3 = 48000;
            }
            if (b0VarD.g()) {
                b0VarD.r(36);
            }
            iH = (1 << b0VarD.h(2)) * i3;
            jJ1 = h6.q0.j1(iH3, 1000000L, i3);
        }
        int i5 = iH;
        long j = jJ1;
        int iN2 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            iN2 += n(b0VarD, f, true);
        }
        if (i4 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(n(b0VarD, g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i5, iN + iN2 + (atomicInteger2.get() != 0 ? n(b0VarD, h, true) : 0), j, 0);
    }

    public static int m(byte[] bArr) {
        h6.b0 b0VarD = d(bArr);
        b0VarD.r(32);
        return n(b0VarD, i, true) + 1;
    }

    private static int n(h6.b0 b0Var, int[] iArr, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 3 && b0Var.g(); i4++) {
            i3++;
        }
        if (z) {
            int i5 = 0;
            while (i2 < i3) {
                i5 += 1 << iArr[i2];
                i2++;
            }
            i2 = i5;
        }
        return i2 + b0Var.h(iArr[i3]);
    }
}
