package p098u;

/* JADX INFO: compiled from: LayoutSettings.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N f19932f = new b().b(1.0f).d(0.0f).e(0.0f).f(1.0f).c(1.0f).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f19935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f19936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f19937e;

    /* JADX INFO: compiled from: LayoutSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f19938a = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f19939b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f19940c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f19941d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f19942e = 0.0f;

        public N a() {
            return new N(this.f19938a, this.f19939b, this.f19940c, this.f19941d, this.f19942e);
        }

        public b b(float f5) {
            this.f19938a = f5;
            return this;
        }

        public b c(float f5) {
            this.f19942e = f5;
            return this;
        }

        public b d(float f5) {
            this.f19939b = f5;
            return this;
        }

        public b e(float f5) {
            this.f19940c = f5;
            return this;
        }

        public b f(float f5) {
            this.f19941d = f5;
            return this;
        }
    }

    public float a() {
        return this.f19933a;
    }

    public float b() {
        return this.f19937e;
    }

    public float c() {
        return this.f19934b;
    }

    public float d() {
        return this.f19935c;
    }

    public float e() {
        return this.f19936d;
    }

    private N(float f5, float f6, float f7, float f8, float f9) {
        this.f19933a = f5;
        this.f19934b = f6;
        this.f19935c = f7;
        this.f19936d = f8;
        this.f19937e = f9;
    }
}
