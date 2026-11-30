package dn0;

import java.util.concurrent.Callable;
import qm0.f;
import qm0.j;
import qm0.k;
import qm0.l;
import um0.e;
import vm0.c;
import vm0.d;
import xm0.b;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {
    static volatile c<? super Throwable> a;
    static volatile d<? super Runnable, ? extends Runnable> b;
    static volatile d<? super Callable<k>, ? extends k> c;
    static volatile d<? super Callable<k>, ? extends k> d;
    static volatile d<? super Callable<k>, ? extends k> e;
    static volatile d<? super Callable<k>, ? extends k> f;
    static volatile d<? super k, ? extends k> g;
    static volatile d<? super f, ? extends f> h;
    static volatile d<? super qm0.c, ? extends qm0.c> i;
    static volatile d<? super l, ? extends l> j;

    static <T, R> R a(d<T, R> dVar, T t) {
        try {
            return dVar.apply(t);
        } catch (Throwable th) {
            throw cn0.a.a(th);
        }
    }

    static k b(d<? super Callable<k>, ? extends k> dVar, Callable<k> callable) {
        return (k) b.c(a(dVar, callable), "Scheduler Callable result can't be null");
    }

    static k c(Callable<k> callable) {
        try {
            return (k) b.c(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw cn0.a.a(th);
        }
    }

    public static k d(Callable<k> callable) {
        b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<k>, ? extends k> dVar = c;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static k e(Callable<k> callable) {
        b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<k>, ? extends k> dVar = e;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static k f(Callable<k> callable) {
        b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<k>, ? extends k> dVar = f;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static k g(Callable<k> callable) {
        b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<k>, ? extends k> dVar = d;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    static boolean h(Throwable th) {
        return (th instanceof um0.c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof um0.a);
    }

    public static <T> qm0.c<T> i(qm0.c<T> cVar) {
        d<? super qm0.c, ? extends qm0.c> dVar = i;
        return dVar != null ? (qm0.c) a(dVar, cVar) : cVar;
    }

    public static <T> f<T> j(f<T> fVar) {
        d<? super f, ? extends f> dVar = h;
        return dVar != null ? (f) a(dVar, fVar) : fVar;
    }

    public static <T> l<T> k(l<T> lVar) {
        d<? super l, ? extends l> dVar = j;
        return dVar != null ? (l) a(dVar, lVar) : lVar;
    }

    public static void l(Throwable th) {
        c<? super Throwable> cVar = a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!h(th)) {
            th = new e(th);
        }
        if (cVar != null) {
            try {
                cVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                q(th2);
            }
        }
        th.printStackTrace();
        q(th);
    }

    public static k m(k kVar) {
        d<? super k, ? extends k> dVar = g;
        return dVar == null ? kVar : (k) a(dVar, kVar);
    }

    public static Runnable n(Runnable runnable) {
        b.c(runnable, "run is null");
        d<? super Runnable, ? extends Runnable> dVar = b;
        return dVar == null ? runnable : (Runnable) a(dVar, runnable);
    }

    public static <T> qm0.d<? super T> o(qm0.c<T> cVar, qm0.d<? super T> dVar) {
        return dVar;
    }

    public static <T> j<? super T> p(f<T> fVar, j<? super T> jVar) {
        return jVar;
    }

    static void q(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
