package wg;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class p<Z> implements v<Z> {
    private final boolean a;
    private final boolean b;
    private final v<Z> c;
    private final a d;
    private final ug.f e;
    private int f;
    private boolean g;

    interface a {
        void b(ug.f fVar, p<?> pVar);
    }

    p(v<Z> vVar, boolean z, boolean z2, ug.f fVar, a aVar) {
        this.c = (v) ph.k.e(vVar);
        this.a = z;
        this.b = z2;
        this.e = fVar;
        this.d = (a) ph.k.e(aVar);
    }

    @Override // wg.v
    public synchronized void a() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.a();
        }
    }

    @Override // wg.v
    public Class<Z> b() {
        return this.c.b();
    }

    synchronized void c() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    v<Z> d() {
        return this.c;
    }

    boolean e() {
        return this.a;
    }

    void f() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.b(this.e, this);
        }
    }

    @Override // wg.v
    public Z get() {
        return this.c.get();
    }

    @Override // wg.v
    public int getSize() {
        return this.c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
