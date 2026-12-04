package p023e1;

/* JADX INFO: compiled from: MpegAudioUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f16980a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f16981b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f16982c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f16983d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f16984e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f16985f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f16986g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: compiled from: MpegAudioUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f16991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f16993g;

        public a() {
        }

        public boolean a(int i5) {
            int i6;
            int i7;
            int i8;
            int i9;
            if (!F.l(i5) || (i6 = (i5 >>> 19) & 3) == 1 || (i7 = (i5 >>> 17) & 3) == 0 || (i8 = (i5 >>> 12) & 15) == 0 || i8 == 15 || (i9 = (i5 >>> 10) & 3) == 3) {
                return false;
            }
            this.f16987a = i6;
            this.f16988b = F.f16980a[3 - i7];
            int i10 = F.f16981b[i9];
            this.f16990d = i10;
            if (i6 == 2) {
                this.f16990d = i10 / 2;
            } else if (i6 == 0) {
                this.f16990d = i10 / 4;
            }
            int i11 = (i5 >>> 9) & 1;
            this.f16993g = F.k(i6, i7);
            if (i7 == 3) {
                int i12 = i6 == 3 ? F.f16982c[i8 - 1] : F.f16983d[i8 - 1];
                this.f16992f = i12;
                this.f16989c = (((i12 * 12) / this.f16990d) + i11) * 4;
            } else {
                if (i6 == 3) {
                    int i13 = i7 == 2 ? F.f16984e[i8 - 1] : F.f16985f[i8 - 1];
                    this.f16992f = i13;
                    this.f16989c = ((i13 * 144) / this.f16990d) + i11;
                } else {
                    int i14 = F.f16986g[i8 - 1];
                    this.f16992f = i14;
                    this.f16989c = (((i7 == 1 ? 72 : 144) * i14) / this.f16990d) + i11;
                }
            }
            this.f16991e = ((i5 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f16987a = aVar.f16987a;
            this.f16988b = aVar.f16988b;
            this.f16989c = aVar.f16989c;
            this.f16990d = aVar.f16990d;
            this.f16991e = aVar.f16991e;
            this.f16992f = aVar.f16992f;
            this.f16993g = aVar.f16993g;
        }
    }

    public static int j(int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        if (!l(i5) || (i6 = (i5 >>> 19) & 3) == 1 || (i7 = (i5 >>> 17) & 3) == 0 || (i8 = (i5 >>> 12) & 15) == 0 || i8 == 15 || (i9 = (i5 >>> 10) & 3) == 3) {
            return -1;
        }
        int i11 = f16981b[i9];
        if (i6 == 2) {
            i11 /= 2;
        } else if (i6 == 0) {
            i11 /= 4;
        }
        int i12 = (i5 >>> 9) & 1;
        if (i7 == 3) {
            return ((((i6 == 3 ? f16982c[i8 - 1] : f16983d[i8 - 1]) * 12) / i11) + i12) * 4;
        }
        if (i6 == 3) {
            i10 = i7 == 2 ? f16984e[i8 - 1] : f16985f[i8 - 1];
        } else {
            i10 = f16986g[i8 - 1];
        }
        if (i6 == 3) {
            return ((i10 * 144) / i11) + i12;
        }
        return (((i7 == 1 ? 72 : 144) * i10) / i11) + i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i5, int i6) {
        if (i6 == 1) {
            return i5 == 3 ? 1152 : 576;
        }
        if (i6 == 2) {
            return 1152;
        }
        if (i6 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i5) {
        return (i5 & (-2097152)) == -2097152;
    }

    public static int m(int i5) {
        int i6;
        int i7;
        if (!l(i5) || (i6 = (i5 >>> 19) & 3) == 1 || (i7 = (i5 >>> 17) & 3) == 0) {
            return -1;
        }
        int i8 = (i5 >>> 12) & 15;
        int i9 = (i5 >>> 10) & 3;
        if (i8 == 0 || i8 == 15 || i9 == 3) {
            return -1;
        }
        return k(i6, i7);
    }
}
