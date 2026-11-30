package xn0;

/* JADX INFO: loaded from: classes31.dex */
public abstract class f<T> implements h<T> {
    public static <T> f<T> c(c<? extends T> cVar) {
        co0.b.c(cVar, "observableSource is null");
        return io0.a.j(new eo0.a(cVar, null));
    }

    @Override // xn0.h
    public final void a(g<? super T> gVar) {
        co0.b.c(gVar, "observer is null");
        g<? super T> gVarO = io0.a.o(this, gVar);
        co0.b.c(gVarO, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            d(gVarO);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            zn0.b.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final T b() {
        do0.a aVar = new do0.a();
        a(aVar);
        return (T) aVar.b();
    }

    protected abstract void d(g<? super T> gVar);

    public final f<T> e(e eVar) {
        co0.b.c(eVar, "scheduler is null");
        return io0.a.j(new fo0.a(this, eVar));
    }
}
