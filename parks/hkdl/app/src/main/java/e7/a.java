package e7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    private static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {
        public final int a;
        public final int b;
        public final String c;

        private b(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }
    }

    public static byte[] a(int i, int i2) {
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            int[] iArr = a;
            if (i5 >= iArr.length) {
                break;
            }
            if (i == iArr[i5]) {
                i4 = i5;
            }
            i5++;
        }
        int i10 = -1;
        while (true) {
            int[] iArr2 = b;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i10 = i3;
            }
            i3++;
        }
        if (i != -1 && i10 != -1) {
            return b(2, i4, i10);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    public static byte[] b(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & BmTrackAnimation.TRACK_MOVE_FORWARD) | ((i3 << 3) & 120))};
    }

    private static int c(z5.d0 d0Var) {
        int iH = d0Var.h(5);
        return iH == 31 ? d0Var.h(6) + 32 : iH;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int d(z5.d0 d0Var) throws x5.w {
        int iH = d0Var.h(4);
        if (iH == 15) {
            if (d0Var.b() >= 24) {
                return d0Var.h(24);
            }
            throw x5.w.a("AAC header insufficient data", (Throwable) null);
        }
        if (iH < 13) {
            return a[iH];
        }
        throw x5.w.a("AAC header wrong Sampling Frequency Index", (Throwable) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static b e(z5.d0 d0Var, boolean z) throws x5.w {
        int iC = c(d0Var);
        int iD = d(d0Var);
        int iH = d0Var.h(4);
        String str = "mp4a.40." + iC;
        if (iC == 5 || iC == 29) {
            iD = d(d0Var);
            iC = c(d0Var);
            if (iC == 22) {
                iH = d0Var.h(4);
            }
        }
        if (z) {
            if (iC != 1 && iC != 2 && iC != 3 && iC != 4 && iC != 6 && iC != 7 && iC != 17) {
                switch (iC) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw x5.w.e("Unsupported audio object type: " + iC);
                }
            }
            g(d0Var, iC, iH);
            switch (iC) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = d0Var.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw x5.w.e("Unsupported epConfig: " + iH2);
                    }
                    break;
            }
        }
        int i = b[iH];
        if (i != -1) {
            return new b(iD, i, str);
        }
        throw x5.w.a((String) null, (Throwable) null);
    }

    public static b f(byte[] bArr) throws x5.w {
        return e(new z5.d0(bArr), false);
    }

    private static void g(z5.d0 d0Var, int i, int i2) {
        if (d0Var.g()) {
            z5.v.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (d0Var.g()) {
            d0Var.r(14);
        }
        boolean zG = d0Var.g();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            d0Var.r(3);
        }
        if (zG) {
            if (i == 22) {
                d0Var.r(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                d0Var.r(3);
            }
            d0Var.r(1);
        }
    }
}
