package dh;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class l {
    public static final l a = new a();
    public static final l b = new b();
    public static final l c = new e();
    public static final l d = new c();
    public static final l e;
    public static final l f;
    public static final l g;
    public static final ug.h<l> h;
    static final boolean i;

    private static class a extends l {
        a() {
        }

        @Override // dh.l
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // dh.l
        public float b(int i, int i2, int i3, int i4) {
            int iMin = Math.min(i2 / i4, i / i3);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    private static class b extends l {
        b() {
        }

        @Override // dh.l
        public g a(int i, int i2, int i3, int i4) {
            return g.MEMORY;
        }

        @Override // dh.l
        public float b(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    private static class c extends l {
        c() {
        }

        @Override // dh.l
        public g a(int i, int i2, int i3, int i4) {
            return b(i, i2, i3, i4) == 1.0f ? g.QUALITY : l.c.a(i, i2, i3, i4);
        }

        @Override // dh.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, l.c.b(i, i2, i3, i4));
        }
    }

    private static class d extends l {
        d() {
        }

        @Override // dh.l
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // dh.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    private static class e extends l {
        e() {
        }

        @Override // dh.l
        public g a(int i, int i2, int i3, int i4) {
            return l.i ? g.QUALITY : g.MEMORY;
        }

        @Override // dh.l
        public float b(int i, int i2, int i3, int i4) {
            if (l.i) {
                return Math.min(i3 / i, i4 / i2);
            }
            int iMax = Math.max(i2 / i4, i / i3);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    private static class f extends l {
        f() {
        }

        @Override // dh.l
        public g a(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // dh.l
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
        h = ug.h.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        i = true;
    }

    public abstract g a(int i2, int i3, int i4, int i5);

    public abstract float b(int i2, int i3, int i4, int i5);
}
