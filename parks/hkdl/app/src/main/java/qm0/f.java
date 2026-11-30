package qm0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class f<T> implements i<T> {
    public static <T> f<T> b(h<T> hVar) {
        xm0.b.c(hVar, "source is null");
        return dn0.a.j(new zm0.b(hVar));
    }

    private f<T> c(vm0.c<? super T> cVar, vm0.c<? super Throwable> cVar2, vm0.a aVar, vm0.a aVar2) {
        xm0.b.c(cVar, "onNext is null");
        xm0.b.c(cVar2, "onError is null");
        xm0.b.c(aVar, "onComplete is null");
        xm0.b.c(aVar2, "onAfterTerminate is null");
        return dn0.a.j(new zm0.c(this, cVar, cVar2, aVar, aVar2));
    }

    @Override // qm0.i
    public final void a(j<? super T> jVar) {
        xm0.b.c(jVar, "observer is null");
        try {
            j<? super T> jVarP = dn0.a.p(this, jVar);
            xm0.b.c(jVarP, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            g(jVarP);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            um0.b.b(th);
            dn0.a.l(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final f<T> d(vm0.c<? super Throwable> cVar) {
        vm0.c<? super T> cVarA = xm0.a.a();
        vm0.a aVar = xm0.a.c;
        return c(cVarA, cVar, aVar, aVar);
    }

    public final c<T> e(long j) {
        if (j >= 0) {
            return dn0.a.i(new zm0.d(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public final c<T> f() {
        return e(0L);
    }

    protected abstract void g(j<? super T> jVar);
}
