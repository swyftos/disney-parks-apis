package zg;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class u<Z> implements v<Z>, th.a.f {
    private static final x4.g<u<?>> e = th.a.d(20, new a());
    private final th.c a = th.c.a();
    private v<Z> b;
    private boolean c;
    private boolean d;

    class a implements th.a.d<u<?>> {
        a() {
        }

        @Override // th.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u<?> create() {
            return new u<>();
        }
    }

    u() {
    }

    private void b(v<Z> vVar) {
        this.d = false;
        this.c = true;
        this.b = vVar;
    }

    static <Z> u<Z> d(v<Z> vVar) {
        u<Z> uVar = (u) sh.k.d((u) e.acquire());
        uVar.b(vVar);
        return uVar;
    }

    private void f() {
        this.b = null;
        e.a(this);
    }

    @Override // zg.v
    public Class<Z> a() {
        return this.b.a();
    }

    @Override // zg.v
    public synchronized void c() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.b.c();
            f();
        }
    }

    @Override // th.a.f
    public th.c e() {
        return this.a;
    }

    synchronized void g() {
        this.a.c();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            c();
        }
    }

    @Override // zg.v
    public Z get() {
        return this.b.get();
    }

    @Override // zg.v
    public int getSize() {
        return this.b.getSize();
    }
}
