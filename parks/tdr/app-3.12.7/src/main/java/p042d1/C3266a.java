package p042d1;

import M0.m;
import M0.u;
import androidx.media3.common.ParserException;

/* JADX INFO: renamed from: d1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AacUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3266a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f32550a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f32551b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: d1.a$b */
    /* JADX INFO: compiled from: AacUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f32554c;

        private b(int i10, int i11, String str) {
            this.f32552a = i10;
            this.f32553b = i11;
            this.f32554c = str;
        }
    }

    public static byte[] a(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & 120))};
    }

    private static int b(u uVar) {
        int iH = uVar.h(5);
        return iH == 31 ? uVar.h(6) + 32 : iH;
    }

    private static int c(u uVar) throws ParserException {
        int iH = uVar.h(4);
        if (iH == 15) {
            if (uVar.b() >= 24) {
                return uVar.h(24);
            }
            throw ParserException.a("AAC header insufficient data", null);
        }
        if (iH < 13) {
            return f32550a[iH];
        }
        throw ParserException.a("AAC header wrong Sampling Frequency Index", null);
    }

    public static b d(u uVar, boolean z10) throws ParserException {
        int iB = b(uVar);
        int iC = c(uVar);
        int iH = uVar.h(4);
        String str = "mp4a.40." + iB;
        if (iB == 5 || iB == 29) {
            iC = c(uVar);
            iB = b(uVar);
            if (iB == 22) {
                iH = uVar.h(4);
            }
        }
        if (z10) {
            if (iB != 1 && iB != 2 && iB != 3 && iB != 4 && iB != 6 && iB != 7 && iB != 17) {
                switch (iB) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.c("Unsupported audio object type: " + iB);
                }
            }
            f(uVar, iB, iH);
            switch (iB) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = uVar.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw ParserException.c("Unsupported epConfig: " + iH2);
                    }
                    break;
            }
        }
        int i10 = f32551b[iH];
        if (i10 != -1) {
            return new b(iC, i10, str);
        }
        throw ParserException.a(null, null);
    }

    public static b e(byte[] bArr) throws ParserException {
        return d(new u(bArr), false);
    }

    private static void f(u uVar, int i10, int i11) {
        if (uVar.g()) {
            m.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (uVar.g()) {
            uVar.r(14);
        }
        boolean zG = uVar.g();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            uVar.r(3);
        }
        if (zG) {
            if (i10 == 22) {
                uVar.r(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                uVar.r(3);
            }
            uVar.r(1);
        }
    }
}
