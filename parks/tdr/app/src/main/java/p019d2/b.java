package p019d2;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f16873i = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f16874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f16879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f16881h;

    /* JADX INFO: compiled from: Constraints.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16882a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f16883b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        m f16884c = m.NOT_REQUIRED;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16885d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f16886e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f16887f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f16888g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f16889h = new c();

        public b a() {
            return new b(this);
        }

        public a b(m mVar) {
            this.f16884c = mVar;
            return this;
        }
    }

    public b() {
        this.f16874a = m.NOT_REQUIRED;
        this.f16879f = -1L;
        this.f16880g = -1L;
        this.f16881h = new c();
    }

    public c a() {
        return this.f16881h;
    }

    public m b() {
        return this.f16874a;
    }

    public long c() {
        return this.f16879f;
    }

    public long d() {
        return this.f16880g;
    }

    public boolean e() {
        return this.f16881h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f16875b == bVar.f16875b && this.f16876c == bVar.f16876c && this.f16877d == bVar.f16877d && this.f16878e == bVar.f16878e && this.f16879f == bVar.f16879f && this.f16880g == bVar.f16880g && this.f16874a == bVar.f16874a) {
            return this.f16881h.equals(bVar.f16881h);
        }
        return false;
    }

    public boolean f() {
        return this.f16877d;
    }

    public boolean g() {
        return this.f16875b;
    }

    public boolean h() {
        return this.f16876c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f16874a.hashCode() * 31) + (this.f16875b ? 1 : 0)) * 31) + (this.f16876c ? 1 : 0)) * 31) + (this.f16877d ? 1 : 0)) * 31) + (this.f16878e ? 1 : 0)) * 31;
        long j5 = this.f16879f;
        int i5 = (iHashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f16880g;
        return ((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.f16881h.hashCode();
    }

    public boolean i() {
        return this.f16878e;
    }

    public void j(c cVar) {
        this.f16881h = cVar;
    }

    public void k(m mVar) {
        this.f16874a = mVar;
    }

    public void l(boolean z4) {
        this.f16877d = z4;
    }

    public void m(boolean z4) {
        this.f16875b = z4;
    }

    public void n(boolean z4) {
        this.f16876c = z4;
    }

    public void o(boolean z4) {
        this.f16878e = z4;
    }

    public void p(long j5) {
        this.f16879f = j5;
    }

    public void q(long j5) {
        this.f16880g = j5;
    }

    b(a aVar) {
        this.f16874a = m.NOT_REQUIRED;
        this.f16879f = -1L;
        this.f16880g = -1L;
        this.f16881h = new c();
        this.f16875b = aVar.f16882a;
        this.f16876c = aVar.f16883b;
        this.f16874a = aVar.f16884c;
        this.f16877d = aVar.f16885d;
        this.f16878e = aVar.f16886e;
        this.f16881h = aVar.f16889h;
        this.f16879f = aVar.f16887f;
        this.f16880g = aVar.f16888g;
    }

    public b(b bVar) {
        this.f16874a = m.NOT_REQUIRED;
        this.f16879f = -1L;
        this.f16880g = -1L;
        this.f16881h = new c();
        this.f16875b = bVar.f16875b;
        this.f16876c = bVar.f16876c;
        this.f16874a = bVar.f16874a;
        this.f16877d = bVar.f16877d;
        this.f16878e = bVar.f16878e;
        this.f16881h = bVar.f16881h;
    }
}
