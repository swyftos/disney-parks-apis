package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class i extends k {

    private static final class a<V> implements Runnable {
        final Future<V> a;
        final h<? super V> b;

        a(Future<V> future, h<? super V> hVar) {
            this.a = future;
            this.b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.a;
            if ((future instanceof ma0.a) && (thA = ma0.b.a((ma0.a) future)) != null) {
                this.b.onFailure(thA);
                return;
            }
            try {
                this.b.onSuccess(i.b(this.a));
            } catch (ExecutionException e) {
                this.b.onFailure(e.getCause());
            } catch (Throwable th) {
                this.b.onFailure(th);
            }
        }

        public String toString() {
            return com.google.common.base.m.c(this).k(this.b).toString();
        }
    }

    public static <V> void a(p<V> pVar, h<? super V> hVar, Executor executor) {
        com.google.common.base.s.s(hVar);
        pVar.addListener(new a(pVar, hVar), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        com.google.common.base.s.D(future.isDone(), "Future was expected to be done: %s", future);
        return (V) y.a(future);
    }

    public static <V> p<V> c() {
        l.a<Object> aVar = l.a.h;
        return aVar != null ? aVar : new l.a();
    }

    public static <V> p<V> d(Throwable th) {
        com.google.common.base.s.s(th);
        return new l.b(th);
    }

    public static <V> p<V> e(V v) {
        return v == null ? (p<V>) l.b : new l(v);
    }

    public static <I, O> p<O> f(p<I> pVar, com.google.common.base.k<? super I, ? extends O> kVar, Executor executor) {
        return b.F(pVar, kVar, executor);
    }
}
