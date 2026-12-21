package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class o<Z> implements p317y3.c<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f25324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p317y3.c<Z> f25326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f25327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p291w3.e f25328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25330g;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void b(p291w3.e eVar, o<?> oVar);
    }

    o(p317y3.c<Z> cVar, boolean z10, boolean z11, p291w3.e eVar, a aVar) {
        this.f25326c = (p317y3.c) Q3.k.d(cVar);
        this.f25324a = z10;
        this.f25325b = z11;
        this.f25328e = eVar;
        this.f25327d = (a) Q3.k.d(aVar);
    }

    synchronized void a() {
        if (this.f25330g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f25329f++;
    }

    @Override // p317y3.c
    public synchronized void b() {
        if (this.f25329f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f25330g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f25330g = true;
        if (this.f25325b) {
            this.f25326c.b();
        }
    }

    @Override // p317y3.c
    public Class<Z> c() {
        return this.f25326c.c();
    }

    @Override // p317y3.c
    public int d() {
        return this.f25326c.d();
    }

    p317y3.c<Z> e() {
        return this.f25326c;
    }

    boolean f() {
        return this.f25324a;
    }

    void g() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f25329f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f25329f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f25327d.b(this.f25328e, this);
        }
    }

    @Override // p317y3.c
    public Z get() {
        return this.f25326c.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f25324a + ", listener=" + this.f25327d + ", key=" + this.f25328e + ", acquired=" + this.f25329f + ", isRecycled=" + this.f25330g + ", resource=" + this.f25326c + '}';
    }
}
