package gh;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class m {
    public static final m a = new a();
    public static final m b = new b();
    public static final m c = new e();
    public static final m d = new c();
    public static final m e;
    public static final m f;
    public static final m g;
    public static final xg.g<m> h;
    static final boolean i;

    private static class a extends m {
        a() {
        }

        @Override // gh.m
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // gh.m
        public float b(int i, int i2, int i3, int i4) {
            int iMin = Math.min(i2 / i4, i / i3);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    private static class b extends m {
        b() {
        }

        @Override // gh.m
        public g a(int i, int i2, int i3, int i4) {
            return g.MEMORY;
        }

        @Override // gh.m
        public float b(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    private static class c extends m {
        c() {
        }

        @Override // gh.m
        public g a(int i, int i2, int i3, int i4) {
            return b(i, i2, i3, i4) == 1.0f ? g.QUALITY : m.c.a(i, i2, i3, i4);
        }

        @Override // gh.m
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, m.c.b(i, i2, i3, i4));
        }
    }

    private static class d extends m {
        d() {
        }

        @Override // gh.m
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // gh.m
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    private static class e extends m {
        e() {
        }

        @Override // gh.m
        public g a(int i, int i2, int i3, int i4) {
            return m.i ? g.QUALITY : g.MEMORY;
        }

        @Override // gh.m
        public float b(int i, int i2, int i3, int i4) {
            if (m.i) {
                return Math.min(i3 / i, i4 / i2);
            }
            int iMax = Math.max(i2 / i4, i / i3);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    private static class f extends m {
        f() {
        }

        @Override // gh.m
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // gh.m
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        e = dVar;
        f = new f();
        g = dVar;
        h = xg.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        i = true;
    }

    public abstract g a(int i2, int i3, int i4, int i5);

    public abstract float b(int i2, int i3, int i4, int i5);
}
