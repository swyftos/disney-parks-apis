package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j0 {
    private static final String[] a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    private static final int[] b = {44100, 48000, 32000};
    private static final int[] c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    private static final int[] e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    private static final int[] f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    private static final int[] g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static final class a {
        public int a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a() {
        }

        public boolean a(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            if (!j0.l(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.a = i2;
            this.b = j0.a[3 - i3];
            int i10 = j0.b[i5];
            this.d = i10;
            if (i2 == 2) {
                this.d = i10 / 2;
            } else if (i2 == 0) {
                this.d = i10 / 4;
            }
            int i11 = (i >>> 9) & 1;
            this.g = j0.k(i2, i3);
            if (i3 == 3) {
                int i12 = i2 == 3 ? j0.c[i4 - 1] : j0.d[i4 - 1];
                this.f = i12;
                this.c = (((i12 * 12) / this.d) + i11) * 4;
            } else {
                if (i2 == 3) {
                    int i13 = i3 == 2 ? j0.e[i4 - 1] : j0.f[i4 - 1];
                    this.f = i13;
                    this.c = ((i13 * 144) / this.d) + i11;
                } else {
                    int i14 = j0.g[i4 - 1];
                    this.f = i14;
                    this.c = (((i3 == 1 ? 72 : 144) * i14) / this.d) + i11;
                }
            }
            this.e = ((i >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    public static int j(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i10;
        if (!l(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i11 = b[i5];
        if (i2 == 2) {
            i11 /= 2;
        } else if (i2 == 0) {
            i11 /= 4;
        }
        int i12 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? c[i4 - 1] : d[i4 - 1]) * 12) / i11) + i12) * 4;
        }
        if (i2 == 3) {
            i10 = i3 == 2 ? e[i4 - 1] : f[i4 - 1];
        } else {
            i10 = g[i4 - 1];
        }
        if (i2 == 3) {
            return ((i10 * 144) / i11) + i12;
        }
        return (((i3 == 1 ? 72 : 144) * i10) / i11) + i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i, int i2) {
        if (i2 == 1) {
            return i == 3 ? 1152 : 576;
        }
        if (i2 == 2) {
            return 1152;
        }
        if (i2 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i) {
        return (i & (-2097152)) == -2097152;
    }

    public static int m(int i) {
        int i2;
        int i3;
        if (!l(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 == 0 || i4 == 15 || i5 == 3) {
            return -1;
        }
        return k(i2, i3);
    }
}
