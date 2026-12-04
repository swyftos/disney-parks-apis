package Tb;

import Yb.i;
import Yb.j;
import Yb.k;
import Yb.l;
import Yb.m;
import Yb.n;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import rx.exceptions.OnErrorFailedException;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c<T> {
    static final fc.b b = fc.d.b().c();
    final a<T> a;

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> extends Xb.b<g<? super T>> {
    }

    /* JADX INFO: compiled from: Observable.java */
    public interface b<R, T> extends Xb.d<g<? super R>, g<? super T>> {
    }

    /* JADX INFO: renamed from: Tb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Observable.java */
    public interface InterfaceC0047c<T, R> extends Xb.d<c<T>, c<R>> {
    }

    protected c(a<T> aVar) {
        this.a = aVar;
    }

    public static <T1, T2, R> c<R> c(c<? extends T1> cVar, c<? extends T2> cVar2, Xb.e<? super T1, ? super T2, ? extends R> eVar) {
        return d(Arrays.asList(cVar, cVar2), Xb.g.a(eVar));
    }

    public static <T, R> c<R> d(List<? extends c<? extends T>> list, Xb.f<? extends R> fVar) {
        return g(new Yb.c(list, fVar));
    }

    public static <T> c<T> g(a<T> aVar) {
        return new c<>(b.a(aVar));
    }

    public static c<Long> l(long j, long j2, TimeUnit timeUnit) {
        return m(j, j2, timeUnit, gc.a.a());
    }

    public static c<Long> m(long j, long j2, TimeUnit timeUnit, f fVar) {
        return g(new Yb.f(j, j2, timeUnit, fVar));
    }

    static <T> h u(g<? super T> gVar, c<T> cVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("subscriber can not be null");
        }
        if (cVar.a == null) {
            throw new IllegalStateException("onSubscribe function can not be null.");
        }
        gVar.h();
        if (!(gVar instanceof ec.a)) {
            gVar = new ec.a(gVar);
        }
        try {
            fc.b bVar = b;
            bVar.e(cVar, cVar.a).a(gVar);
            return bVar.d(gVar);
        } catch (Throwable th) {
            Wb.a.d(th);
            if (gVar.b()) {
                bc.f.a(b.c(th));
            } else {
                try {
                    gVar.onError(b.c(th));
                } catch (Throwable th2) {
                    Wb.a.d(th2);
                    OnErrorFailedException onErrorFailedException = new OnErrorFailedException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                    b.c(onErrorFailedException);
                    throw onErrorFailedException;
                }
            }
            return ic.e.c();
        }
    }

    public static c<Long> y(long j, TimeUnit timeUnit) {
        return z(j, timeUnit, gc.a.a());
    }

    public static c<Long> z(long j, TimeUnit timeUnit, f fVar) {
        return g(new Yb.e(j, timeUnit, fVar));
    }

    public final h A(g<? super T> gVar) {
        try {
            gVar.h();
            fc.b bVar = b;
            bVar.e(this, this.a).a(gVar);
            return bVar.d(gVar);
        } catch (Throwable th) {
            Wb.a.d(th);
            try {
                gVar.onError(b.c(th));
                return ic.e.c();
            } catch (Throwable th2) {
                Wb.a.d(th2);
                RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                b.c(runtimeException);
                throw runtimeException;
            }
        }
    }

    public final <R> c<R> b(Class<R> cls) {
        return n(new Yb.h(cls));
    }

    public <R> c<R> f(InterfaceC0047c<? super T, ? extends R> interfaceC0047c) {
        return (c) interfaceC0047c.a(this);
    }

    public final c<T> h(long j, TimeUnit timeUnit) {
        return i(j, timeUnit, gc.a.a());
    }

    public final c<T> i(long j, TimeUnit timeUnit, f fVar) {
        return (c<T>) n(new i(j, timeUnit, fVar));
    }

    public final <U> c<T> j(Xb.d<? super T, ? extends U> dVar) {
        return (c<T>) n(new j(dVar));
    }

    public final c<T> k(Xb.d<? super T, Boolean> dVar) {
        return (c<T>) n(new k(dVar));
    }

    public final <R> c<R> n(b<? extends R, ? super T> bVar) {
        return new c<>(new Yb.d(this.a, bVar));
    }

    public final c<T> o(f fVar) {
        return p(fVar, bc.g.c);
    }

    public final c<T> p(f fVar, int i) {
        return q(fVar, false, i);
    }

    public final c<T> q(f fVar, boolean z, int i) {
        return this instanceof bc.i ? ((bc.i) this).B(fVar) : (c<T>) n(new l(fVar, z, i));
    }

    public final <R> c<R> r(Class<R> cls) {
        return k(bc.c.a(cls)).b(cls);
    }

    public final c<T> s() {
        return (c<T>) n(m.c());
    }

    public final h t(g<? super T> gVar) {
        return u(gVar, this);
    }

    public final h v(Xb.b<? super T> bVar) {
        if (bVar != null) {
            return t(new bc.a(bVar, bc.c.g, Xb.c.a()));
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final h w(Xb.b<? super T> bVar, Xb.b<Throwable> bVar2, Xb.a aVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (bVar2 == null) {
            throw new IllegalArgumentException("onError can not be null");
        }
        if (aVar != null) {
            return t(new bc.a(bVar, bVar2, aVar));
        }
        throw new IllegalArgumentException("onComplete can not be null");
    }

    public final c<T> x(f fVar) {
        return this instanceof bc.i ? ((bc.i) this).B(fVar) : g(new n(this, fVar));
    }
}
