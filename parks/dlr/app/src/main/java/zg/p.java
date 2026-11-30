package zg;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class p<Z> implements v<Z> {
    private final boolean a;
    private final boolean b;
    private final v<Z> c;
    private final a d;
    private final xg.f e;
    private int f;
    private boolean g;

    interface a {
        void d(xg.f fVar, p<?> pVar);
    }

    p(v<Z> vVar, boolean z, boolean z2, xg.f fVar, a aVar) {
        this.c = (v) sh.k.d(vVar);
        this.a = z;
        this.b = z2;
        this.e = fVar;
        this.d = (a) sh.k.d(aVar);
    }

    @Override // zg.v
    public Class<Z> a() {
        return this.c.a();
    }

    synchronized void b() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    @Override // zg.v
    public synchronized void c() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.c();
        }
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
            this.d.d(this.e, this);
        }
    }

    @Override // zg.v
    public Z get() {
        return this.c.get();
    }

    @Override // zg.v
    public int getSize() {
        return this.c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
