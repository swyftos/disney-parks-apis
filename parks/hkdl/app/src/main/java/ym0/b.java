package ym0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class b<T> extends AtomicReference<tm0.b> implements qm0.d<T>, tm0.b {
    private static final long serialVersionUID = -6076952298809384986L;
    final vm0.c<? super T> a;
    final vm0.c<? super Throwable> b;
    final vm0.a c;

    public b(vm0.c<? super T> cVar, vm0.c<? super Throwable> cVar2, vm0.a aVar) {
        this.a = cVar;
        this.b = cVar2;
        this.c = aVar;
    }

    @Override // qm0.d
    public void a(tm0.b bVar) {
        wm0.b.setOnce(this, bVar);
    }

    @Override // tm0.b
    public void dispose() {
        wm0.b.dispose(this);
    }

    @Override // qm0.d
    public void onComplete() {
        lazySet(wm0.b.DISPOSED);
        try {
            this.c.run();
        } catch (Throwable th) {
            um0.b.b(th);
            dn0.a.l(th);
        }
    }

    @Override // qm0.d
    public void onError(Throwable th) {
        lazySet(wm0.b.DISPOSED);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            um0.b.b(th2);
            dn0.a.l(new um0.a(th, th2));
        }
    }

    @Override // qm0.d
    public void onSuccess(T t) {
        lazySet(wm0.b.DISPOSED);
        try {
            this.a.accept(t);
        } catch (Throwable th) {
            um0.b.b(th);
            dn0.a.l(th);
        }
    }
}
