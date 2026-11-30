package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vo extends al {
    public final /* synthetic */ vp a;

    public vo(vp vpVar) {
        this.a = vpVar;
    }

    @Override // hk0.p4
    public final void b() {
        if (this.a.e) {
            return;
        }
        this.a.e = true;
        vp vpVar = this.a;
        Runnable runnable = (Runnable) vpVar.c.get();
        if (runnable != null && a0.d1.a(vpVar.c, runnable, (Object) null)) {
            runnable.run();
        }
        this.a.b.lazySet(null);
        if (this.a.i.getAndIncrement() == 0) {
            this.a.b.lazySet(null);
            vp vpVar2 = this.a;
            if (vpVar2.j) {
                return;
            }
            vpVar2.a.clear();
        }
    }

    @Override // hk0.pa
    public final int c() {
        this.a.j = true;
        return 2;
    }

    @Override // hk0.a1
    public final void clear() {
        this.a.a.clear();
    }

    @Override // hk0.a1
    public final Object d() {
        return this.a.a.d();
    }

    @Override // hk0.a1
    public final boolean isEmpty() {
        return this.a.a.isEmpty();
    }
}
