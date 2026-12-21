package J;

/* JADX INFO: compiled from: ResolutionSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J.a f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3081d;

    c(J.a aVar, d dVar, b bVar, int i10) {
        this.f3078a = aVar;
        this.f3079b = dVar;
        this.f3080c = bVar;
        this.f3081d = i10;
    }

    public int a() {
        return this.f3081d;
    }

    public J.a b() {
        return this.f3078a;
    }

    public b c() {
        return this.f3080c;
    }

    public d d() {
        return this.f3079b;
    }

    /* JADX INFO: compiled from: ResolutionSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private J.a f3082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f3083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f3084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3085d;

        public a() {
            this.f3082a = J.a.f3074c;
            this.f3083b = null;
            this.f3084c = null;
            this.f3085d = 0;
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public c a() {
            return new c(this.f3082a, this.f3083b, this.f3084c, this.f3085d);
        }

        public a c(int i10) {
            this.f3085d = i10;
            return this;
        }

        public a d(J.a aVar) {
            this.f3082a = aVar;
            return this;
        }

        public a e(b bVar) {
            this.f3084c = bVar;
            return this;
        }

        public a f(d dVar) {
            this.f3083b = dVar;
            return this;
        }

        private a(c cVar) {
            this.f3082a = J.a.f3074c;
            this.f3083b = null;
            this.f3084c = null;
            this.f3085d = 0;
            this.f3082a = cVar.b();
            this.f3083b = cVar.d();
            this.f3084c = cVar.c();
            this.f3085d = cVar.a();
        }
    }
}
