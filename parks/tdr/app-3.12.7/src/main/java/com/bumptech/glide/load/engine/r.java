package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class r<Z> implements p317y3.c<Z>, R3.a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p146l0.e<r<?>> f25337e = R3.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R3.c f25338a = R3.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p317y3.c<Z> f25339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25341d;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements R3.a.d<r<?>> {
        a() {
        }

        @Override // R3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r<?> a() {
            return new r<>();
        }
    }

    r() {
    }

    private void a(p317y3.c<Z> cVar) {
        this.f25341d = false;
        this.f25340c = true;
        this.f25339b = cVar;
    }

    static <Z> r<Z> e(p317y3.c<Z> cVar) {
        r<Z> rVar = (r) Q3.k.d(f25337e.b());
        rVar.a(cVar);
        return rVar;
    }

    private void f() {
        this.f25339b = null;
        f25337e.a(this);
    }

    @Override // p317y3.c
    public synchronized void b() {
        this.f25338a.c();
        this.f25341d = true;
        if (!this.f25340c) {
            this.f25339b.b();
            f();
        }
    }

    @Override // p317y3.c
    public Class<Z> c() {
        return this.f25339b.c();
    }

    @Override // p317y3.c
    public int d() {
        return this.f25339b.d();
    }

    @Override // R3.a.f
    public R3.c g() {
        return this.f25338a;
    }

    @Override // p317y3.c
    public Z get() {
        return this.f25339b.get();
    }

    synchronized void h() {
        this.f25338a.c();
        if (!this.f25340c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f25340c = false;
        if (this.f25341d) {
            b();
        }
    }
}
