package p261u;

/* JADX INFO: compiled from: LayoutSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N f54613f = new b().b(1.0f).d(0.0f).e(0.0f).f(1.0f).c(1.0f).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f54614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f54615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f54616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f54617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f54618e;

    /* JADX INFO: compiled from: LayoutSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f54619a = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f54620b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f54621c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f54622d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f54623e = 0.0f;

        public N a() {
            return new N(this.f54619a, this.f54620b, this.f54621c, this.f54622d, this.f54623e);
        }

        public b b(float f10) {
            this.f54619a = f10;
            return this;
        }

        public b c(float f10) {
            this.f54623e = f10;
            return this;
        }

        public b d(float f10) {
            this.f54620b = f10;
            return this;
        }

        public b e(float f10) {
            this.f54621c = f10;
            return this;
        }

        public b f(float f10) {
            this.f54622d = f10;
            return this;
        }
    }

    public float a() {
        return this.f54614a;
    }

    public float b() {
        return this.f54618e;
    }

    public float c() {
        return this.f54615b;
    }

    public float d() {
        return this.f54616c;
    }

    public float e() {
        return this.f54617d;
    }

    private N(float f10, float f11, float f12, float f13, float f14) {
        this.f54614a = f10;
        this.f54615b = f11;
        this.f54616c = f12;
        this.f54617d = f13;
        this.f54618e = f14;
    }
}
