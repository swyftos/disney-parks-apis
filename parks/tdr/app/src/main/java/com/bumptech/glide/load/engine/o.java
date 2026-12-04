package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class o<Z> implements p126z3.c<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p126z3.c<Z> f15848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f15849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p116x3.e f15850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15852g;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void b(p116x3.e eVar, o<?> oVar);
    }

    o(p126z3.c<Z> cVar, boolean z4, boolean z5, p116x3.e eVar, a aVar) {
        this.f15848c = (p126z3.c) R3.k.d(cVar);
        this.f15846a = z4;
        this.f15847b = z5;
        this.f15850e = eVar;
        this.f15849d = (a) R3.k.d(aVar);
    }

    synchronized void a() {
        if (this.f15852g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f15851f++;
    }

    @Override // p126z3.c
    public synchronized void b() {
        if (this.f15851f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f15852g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f15852g = true;
        if (this.f15847b) {
            this.f15848c.b();
        }
    }

    @Override // p126z3.c
    public Class<Z> c() {
        return this.f15848c.c();
    }

    @Override // p126z3.c
    public int d() {
        return this.f15848c.d();
    }

    p126z3.c<Z> e() {
        return this.f15848c;
    }

    boolean f() {
        return this.f15846a;
    }

    void g() {
        boolean z4;
        synchronized (this) {
            int i5 = this.f15851f;
            if (i5 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z4 = true;
            int i6 = i5 - 1;
            this.f15851f = i6;
            if (i6 != 0) {
                z4 = false;
            }
        }
        if (z4) {
            this.f15849d.b(this.f15850e, this);
        }
    }

    @Override // p126z3.c
    public Z get() {
        return this.f15848c.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f15846a + ", listener=" + this.f15849d + ", key=" + this.f15850e + ", acquired=" + this.f15851f + ", isRecycled=" + this.f15852g + ", resource=" + this.f15848c + '}';
    }
}
