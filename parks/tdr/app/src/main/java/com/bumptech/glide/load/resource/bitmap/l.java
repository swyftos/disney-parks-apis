package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: compiled from: DownsampleStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f15932a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f15933b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f15934c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f15935d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f15936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f15937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f15938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p116x3.g<l> f15939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f15940i;

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class a extends l {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i5, int i6, int i7, int i8) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i5, int i6, int i7, int i8) {
            int iMin = Math.min(i6 / i8, i5 / i7);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class b extends l {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i5, int i6, int i7, int i8) {
            return g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i5, int i6, int i7, int i8) {
            int iCeil = (int) Math.ceil(Math.max(i6 / i8, i5 / i7));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class c extends l {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i5, int i6, int i7, int i8) {
            return b(i5, i6, i7, i8) == 1.0f ? g.QUALITY : l.f15934c.a(i5, i6, i7, i8);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i5, int i6, int i7, int i8) {
            return Math.min(1.0f, l.f15934c.b(i5, i6, i7, i8));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class d extends l {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i5, int i6, int i7, int i8) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i5, int i6, int i7, int i8) {
            return Math.max(i7 / i5, i8 / i6);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class e extends l {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i5, int i6, int i7, int i8) {
            return l.f15940i ? g.QUALITY : g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i5, int i6, int i7, int i8) {
            if (l.f15940i) {
                return Math.min(i7 / i5, i8 / i6);
            }
            int iMax = Math.max(i6 / i8, i5 / i7);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class f extends l {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i5, int i6, int i7, int i8) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i5, int i6, int i7, int i8) {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f15936e = dVar;
        f15937f = new f();
        f15938g = dVar;
        f15939h = p116x3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f15940i = true;
    }

    public abstract g a(int i5, int i6, int i7, int i8);

    public abstract float b(int i5, int i6, int i7, int i8);
}
