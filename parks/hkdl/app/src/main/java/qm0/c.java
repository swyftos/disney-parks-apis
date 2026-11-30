package qm0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class c<T> implements e<T> {
    @Override // qm0.e
    public final void a(d<? super T> dVar) {
        xm0.b.c(dVar, "observer is null");
        d<? super T> dVarO = dn0.a.o(this, dVar);
        xm0.b.c(dVarO, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            e(dVarO);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            um0.b.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final <R> c<R> b(vm0.d<? super T, ? extends R> dVar) {
        xm0.b.c(dVar, "mapper is null");
        return dn0.a.i(new ym0.c(this, dVar));
    }

    public final c<T> c(k kVar) {
        xm0.b.c(kVar, "scheduler is null");
        return dn0.a.i(new ym0.d(this, kVar));
    }

    public final tm0.b d(vm0.c<? super T> cVar, vm0.c<? super Throwable> cVar2, vm0.a aVar) {
        xm0.b.c(cVar, "onSuccess is null");
        xm0.b.c(cVar2, "onError is null");
        xm0.b.c(aVar, "onComplete is null");
        return (tm0.b) f(new ym0.b(cVar, cVar2, aVar));
    }

    protected abstract void e(d<? super T> dVar);

    public final <E extends d<? super T>> E f(E e) {
        a(e);
        return e;
    }
}
