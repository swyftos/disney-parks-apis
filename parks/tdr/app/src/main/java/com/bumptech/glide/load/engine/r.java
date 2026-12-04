package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class r<Z> implements p126z3.c<Z>, S3.a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p062m0.e<r<?>> f15859e = S3.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S3.c f15860a = S3.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p126z3.c<Z> f15861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15863d;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements S3.a.d<r<?>> {
        a() {
        }

        @Override // S3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r<?> a() {
            return new r<>();
        }
    }

    r() {
    }

    private void a(p126z3.c<Z> cVar) {
        this.f15863d = false;
        this.f15862c = true;
        this.f15861b = cVar;
    }

    static <Z> r<Z> e(p126z3.c<Z> cVar) {
        r<Z> rVar = (r) R3.k.d(f15859e.b());
        rVar.a(cVar);
        return rVar;
    }

    private void f() {
        this.f15861b = null;
        f15859e.a(this);
    }

    @Override // p126z3.c
    public synchronized void b() {
        this.f15860a.c();
        this.f15863d = true;
        if (!this.f15862c) {
            this.f15861b.b();
            f();
        }
    }

    @Override // p126z3.c
    public Class<Z> c() {
        return this.f15861b.c();
    }

    @Override // p126z3.c
    public int d() {
        return this.f15861b.d();
    }

    @Override // S3.a.f
    public S3.c g() {
        return this.f15860a;
    }

    @Override // p126z3.c
    public Z get() {
        return this.f15861b.get();
    }

    synchronized void h() {
        this.f15860a.c();
        if (!this.f15862c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f15862c = false;
        if (this.f15863d) {
            b();
        }
    }
}
