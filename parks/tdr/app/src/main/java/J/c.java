package J;

/* JADX INFO: compiled from: ResolutionSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J.a f1350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f1351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f1352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1353d;

    c(J.a aVar, d dVar, b bVar, int i5) {
        this.f1350a = aVar;
        this.f1351b = dVar;
        this.f1352c = bVar;
        this.f1353d = i5;
    }

    public int a() {
        return this.f1353d;
    }

    public J.a b() {
        return this.f1350a;
    }

    public b c() {
        return this.f1352c;
    }

    public d d() {
        return this.f1351b;
    }

    /* JADX INFO: compiled from: ResolutionSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private J.a f1354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f1355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f1356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1357d;

        public a() {
            this.f1354a = J.a.f1346c;
            this.f1355b = null;
            this.f1356c = null;
            this.f1357d = 0;
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public c a() {
            return new c(this.f1354a, this.f1355b, this.f1356c, this.f1357d);
        }

        public a c(int i5) {
            this.f1357d = i5;
            return this;
        }

        public a d(J.a aVar) {
            this.f1354a = aVar;
            return this;
        }

        public a e(b bVar) {
            this.f1356c = bVar;
            return this;
        }

        public a f(d dVar) {
            this.f1355b = dVar;
            return this;
        }

        private a(c cVar) {
            this.f1354a = J.a.f1346c;
            this.f1355b = null;
            this.f1356c = null;
            this.f1357d = 0;
            this.f1354a = cVar.b();
            this.f1355b = cVar.d();
            this.f1356c = cVar.c();
            this.f1357d = cVar.a();
        }
    }
}
