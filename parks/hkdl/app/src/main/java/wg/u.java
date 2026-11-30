package wg;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class u<Z> implements v<Z>, qh.a.f {
    private static final t4.g<u<?>> e = qh.a.d(20, new a());
    private final qh.c a = qh.c.a();
    private v<Z> b;
    private boolean c;
    private boolean d;

    class a implements qh.a.d<u<?>> {
        a() {
        }

        @Override // qh.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u<?> create() {
            return new u<>();
        }
    }

    u() {
    }

    private void c(v<Z> vVar) {
        this.d = false;
        this.c = true;
        this.b = vVar;
    }

    static <Z> u<Z> d(v<Z> vVar) {
        u<Z> uVar = (u) ph.k.e((u) e.a());
        uVar.c(vVar);
        return uVar;
    }

    private void f() {
        this.b = null;
        e.b(this);
    }

    @Override // wg.v
    public synchronized void a() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.b.a();
            f();
        }
    }

    @Override // wg.v
    public Class<Z> b() {
        return this.b.b();
    }

    @Override // qh.a.f
    public qh.c e() {
        return this.a;
    }

    synchronized void g() {
        this.a.c();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            a();
        }
    }

    @Override // wg.v
    public Z get() {
        return this.b.get();
    }

    @Override // wg.v
    public int getSize() {
        return this.b.getSize();
    }
}
