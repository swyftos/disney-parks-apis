package hm0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class f<T> implements h<T> {
    public static <T> f<T> c(c<? extends T> cVar) {
        mm0.b.c(cVar, "observableSource is null");
        return sm0.a.j(new om0.a(cVar, null));
    }

    @Override // hm0.h
    public final void a(g<? super T> gVar) {
        mm0.b.c(gVar, "observer is null");
        g<? super T> gVarO = sm0.a.o(this, gVar);
        mm0.b.c(gVarO, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            d(gVarO);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            jm0.b.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final T b() {
        nm0.a aVar = new nm0.a();
        a(aVar);
        return (T) aVar.b();
    }

    protected abstract void d(g<? super T> gVar);

    public final f<T> e(e eVar) {
        mm0.b.c(eVar, "scheduler is null");
        return sm0.a.j(new pm0.a(this, eVar));
    }
}
