package sm0;

import hm0.e;
import hm0.f;
import hm0.g;
import java.util.concurrent.Callable;
import km0.c;
import km0.d;
import rm0.b;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a {
    static volatile c<? super Throwable> a;
    static volatile d<? super Runnable, ? extends Runnable> b;
    static volatile d<? super Callable<e>, ? extends e> c;
    static volatile d<? super Callable<e>, ? extends e> d;
    static volatile d<? super Callable<e>, ? extends e> e;
    static volatile d<? super Callable<e>, ? extends e> f;
    static volatile d<? super e, ? extends e> g;
    static volatile d<? super f, ? extends f> h;
    static volatile boolean i;

    static <T, R> R a(d<T, R> dVar, T t) {
        try {
            return dVar.apply(t);
        } catch (Throwable th) {
            throw b.a(th);
        }
    }

    static e b(d<? super Callable<e>, ? extends e> dVar, Callable<e> callable) {
        return (e) mm0.b.c(a(dVar, callable), "Scheduler Callable result can't be null");
    }

    static e c(Callable<e> callable) {
        try {
            return (e) mm0.b.c(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw b.a(th);
        }
    }

    public static e d(Callable<e> callable) {
        mm0.b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<e>, ? extends e> dVar = c;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static e e(Callable<e> callable) {
        mm0.b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<e>, ? extends e> dVar = e;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static e f(Callable<e> callable) {
        mm0.b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<e>, ? extends e> dVar = f;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static e g(Callable<e> callable) {
        mm0.b.c(callable, "Scheduler Callable can't be null");
        d<? super Callable<e>, ? extends e> dVar = d;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    static boolean h(Throwable th) {
        return (th instanceof jm0.c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof jm0.a);
    }

    public static boolean i() {
        return i;
    }

    public static <T> f<T> j(f<T> fVar) {
        d<? super f, ? extends f> dVar = h;
        return dVar != null ? (f) a(dVar, fVar) : fVar;
    }

    public static boolean k() {
        return false;
    }

    public static void l(Throwable th) {
        c<? super Throwable> cVar = a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!h(th)) {
            th = new jm0.e(th);
        }
        if (cVar != null) {
            try {
                cVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                p(th2);
            }
        }
        th.printStackTrace();
        p(th);
    }

    public static e m(e eVar) {
        d<? super e, ? extends e> dVar = g;
        return dVar == null ? eVar : (e) a(dVar, eVar);
    }

    public static Runnable n(Runnable runnable) {
        mm0.b.c(runnable, "run is null");
        d<? super Runnable, ? extends Runnable> dVar = b;
        return dVar == null ? runnable : (Runnable) a(dVar, runnable);
    }

    public static <T> g<? super T> o(f<T> fVar, g<? super T> gVar) {
        return gVar;
    }

    static void p(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
