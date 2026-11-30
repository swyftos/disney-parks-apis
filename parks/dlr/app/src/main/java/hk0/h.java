package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h extends AtomicReference implements ck, p4, Runnable {
    public final ck a;
    public final tl b = new tl();
    public final cp c;

    public h(ck ckVar, cp cpVar) {
        this.a = ckVar;
        this.c = cpVar;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        d9.b(this, p4Var);
    }

    @Override // hk0.p4
    public final void b() {
        d9.a((AtomicReference) this);
        tl tlVar = this.b;
        tlVar.getClass();
        d9.a((AtomicReference) tlVar);
    }

    @Override // hk0.ck
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((g) this.c).l(this);
    }
}
