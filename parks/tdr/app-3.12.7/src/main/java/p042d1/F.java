package p042d1;

/* JADX INFO: compiled from: MpegAudioUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f32487a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f32488b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f32489c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f32490d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f32491e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f32492f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f32493g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: compiled from: MpegAudioUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f32495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32500g;

        public a() {
        }

        public boolean a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!F.l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f32494a = i11;
            this.f32495b = F.f32487a[3 - i12];
            int i15 = F.f32488b[i14];
            this.f32497d = i15;
            if (i11 == 2) {
                this.f32497d = i15 / 2;
            } else if (i11 == 0) {
                this.f32497d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f32500g = F.k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? F.f32489c[i13 - 1] : F.f32490d[i13 - 1];
                this.f32499f = i17;
                this.f32496c = (((i17 * 12) / this.f32497d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? F.f32491e[i13 - 1] : F.f32492f[i13 - 1];
                    this.f32499f = i18;
                    this.f32496c = ((i18 * 144) / this.f32497d) + i16;
                } else {
                    int i19 = F.f32493g[i13 - 1];
                    this.f32499f = i19;
                    this.f32496c = (((i12 == 1 ? 72 : 144) * i19) / this.f32497d) + i16;
                }
            }
            this.f32498e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f32494a = aVar.f32494a;
            this.f32495b = aVar.f32495b;
            this.f32496c = aVar.f32496c;
            this.f32497d = aVar.f32497d;
            this.f32498e = aVar.f32498e;
            this.f32499f = aVar.f32499f;
            this.f32500g = aVar.f32500g;
        }
    }

    public static int j(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f32488b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f32489c[i13 - 1] : f32490d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f32491e[i13 - 1] : f32492f[i13 - 1];
        } else {
            i15 = f32493g[i13 - 1];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i16) + i17;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i16) + i17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i10, int i11) {
        if (i11 == 1) {
            return i10 == 3 ? 1152 : 576;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int m(int i10) {
        int i11;
        int i12;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return k(i11, i12);
    }
}
