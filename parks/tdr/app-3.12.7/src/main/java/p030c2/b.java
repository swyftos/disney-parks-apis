package p030c2;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f23085i = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f23086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f23092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f23093h;

    /* JADX INFO: compiled from: Constraints.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f23094a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f23095b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        m f23096c = m.NOT_REQUIRED;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f23097d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f23098e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f23099f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f23100g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f23101h = new c();

        public b a() {
            return new b(this);
        }

        public a b(m mVar) {
            this.f23096c = mVar;
            return this;
        }
    }

    public b() {
        this.f23086a = m.NOT_REQUIRED;
        this.f23091f = -1L;
        this.f23092g = -1L;
        this.f23093h = new c();
    }

    public c a() {
        return this.f23093h;
    }

    public m b() {
        return this.f23086a;
    }

    public long c() {
        return this.f23091f;
    }

    public long d() {
        return this.f23092g;
    }

    public boolean e() {
        return this.f23093h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f23087b == bVar.f23087b && this.f23088c == bVar.f23088c && this.f23089d == bVar.f23089d && this.f23090e == bVar.f23090e && this.f23091f == bVar.f23091f && this.f23092g == bVar.f23092g && this.f23086a == bVar.f23086a) {
            return this.f23093h.equals(bVar.f23093h);
        }
        return false;
    }

    public boolean f() {
        return this.f23089d;
    }

    public boolean g() {
        return this.f23087b;
    }

    public boolean h() {
        return this.f23088c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f23086a.hashCode() * 31) + (this.f23087b ? 1 : 0)) * 31) + (this.f23088c ? 1 : 0)) * 31) + (this.f23089d ? 1 : 0)) * 31) + (this.f23090e ? 1 : 0)) * 31;
        long j10 = this.f23091f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f23092g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f23093h.hashCode();
    }

    public boolean i() {
        return this.f23090e;
    }

    public void j(c cVar) {
        this.f23093h = cVar;
    }

    public void k(m mVar) {
        this.f23086a = mVar;
    }

    public void l(boolean z10) {
        this.f23089d = z10;
    }

    public void m(boolean z10) {
        this.f23087b = z10;
    }

    public void n(boolean z10) {
        this.f23088c = z10;
    }

    public void o(boolean z10) {
        this.f23090e = z10;
    }

    public void p(long j10) {
        this.f23091f = j10;
    }

    public void q(long j10) {
        this.f23092g = j10;
    }

    b(a aVar) {
        this.f23086a = m.NOT_REQUIRED;
        this.f23091f = -1L;
        this.f23092g = -1L;
        this.f23093h = new c();
        this.f23087b = aVar.f23094a;
        this.f23088c = aVar.f23095b;
        this.f23086a = aVar.f23096c;
        this.f23089d = aVar.f23097d;
        this.f23090e = aVar.f23098e;
        this.f23093h = aVar.f23101h;
        this.f23091f = aVar.f23099f;
        this.f23092g = aVar.f23100g;
    }

    public b(b bVar) {
        this.f23086a = m.NOT_REQUIRED;
        this.f23091f = -1L;
        this.f23092g = -1L;
        this.f23093h = new c();
        this.f23087b = bVar.f23087b;
        this.f23088c = bVar.f23088c;
        this.f23086a = bVar.f23086a;
        this.f23089d = bVar.f23089d;
        this.f23090e = bVar.f23090e;
        this.f23093h = bVar.f23093h;
    }
}
