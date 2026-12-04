package A;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p051k.a<?, ?> f30a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* JADX INFO: compiled from: Futures.java */
    class a<I, O> implements A.a<I, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p051k.a f31a;

        a(p051k.a aVar) {
            this.f31a = aVar;
        }

        @Override // A.a
        public com.google.common.util.concurrent.f<O> apply(I i5) {
            return n.p(this.f31a.apply(i5));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: Futures.java */
    class c<I> implements A.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f32a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p051k.a f33b;

        c(androidx.concurrent.futures.c.a aVar, p051k.a aVar2) {
            this.f32a = aVar;
            this.f33b = aVar2;
        }

        @Override // A.c
        public void a(Throwable th) {
            this.f32a.f(th);
        }

        @Override // A.c
        public void onSuccess(I i5) {
            try {
                this.f32a.c(this.f33b.apply(i5));
            } catch (Throwable th) {
                this.f32a.f(th);
            }
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f34a;

        d(com.google.common.util.concurrent.f fVar) {
            this.f34a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f34a.cancel(true);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class e<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f35a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final A.c<? super V> f36b;

        e(Future<V> future, A.c<? super V> cVar) {
            this.f35a = future;
            this.f36b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f36b.onSuccess(n.l(this.f35a));
            } catch (Error | RuntimeException e5) {
                this.f36b.a(e5);
            } catch (ExecutionException e6) {
                Throwable cause = e6.getCause();
                if (cause == null) {
                    this.f36b.a(e6);
                } else {
                    this.f36b.a(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f36b;
        }
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z4, long j5, final androidx.concurrent.futures.c.a aVar) {
        t(fVar, aVar);
        if (!fVar.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: A.j
                @Override // java.lang.Runnable
                public final void run() {
                    n.h(aVar, obj, z4, fVar);
                }
            }, j5, TimeUnit.MILLISECONDS);
            fVar.b(new Runnable() { // from class: A.k
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, p122z.a.a());
        }
        return "TimeoutFuture[" + fVar + "]";
    }

    public static /* synthetic */ Object c(com.google.common.util.concurrent.f fVar, androidx.concurrent.futures.c.a aVar) {
        v(false, fVar, f30a, aVar, p122z.a.a());
        return "nonCancellationPropagating[" + fVar + "]";
    }

    public static /* synthetic */ Object d(final com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, final long j5, final androidx.concurrent.futures.c.a aVar) {
        t(fVar, aVar);
        if (!fVar.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: A.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.f(new TimeoutException("Future[" + fVar + "] is not done within " + j5 + " ms.")));
                }
            }, j5, TimeUnit.MILLISECONDS);
            fVar.b(new Runnable() { // from class: A.f
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, p122z.a.a());
        }
        return "TimeoutFuture[" + fVar + "]";
    }

    public static /* synthetic */ Object f(com.google.common.util.concurrent.f fVar, final androidx.concurrent.futures.c.a aVar) {
        fVar.b(new Runnable() { // from class: A.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.c(null);
            }
        }, p122z.a.a());
        return "transformVoidFuture [" + fVar + "]";
    }

    public static /* synthetic */ void h(androidx.concurrent.futures.c.a aVar, Object obj, boolean z4, com.google.common.util.concurrent.f fVar) {
        aVar.c(obj);
        if (z4) {
            fVar.cancel(true);
        }
    }

    public static <V> void j(com.google.common.util.concurrent.f<V> fVar, A.c<? super V> cVar, Executor executor) {
        p062m0.h.g(cVar);
        fVar.b(new e(fVar, cVar), executor);
    }

    public static <V> com.google.common.util.concurrent.f<List<V>> k(Collection<? extends com.google.common.util.concurrent.f<? extends V>> collection) {
        return new p(new ArrayList(collection), true, p122z.a.a());
    }

    public static <V> V l(Future<V> future) throws ExecutionException {
        p062m0.h.j(future.isDone(), "Future was expected to be done, " + future);
        return (V) m(future);
    }

    public static <V> V m(Future<V> future) throws ExecutionException {
        V v4;
        boolean z4 = false;
        while (true) {
            try {
                v4 = future.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return v4;
    }

    public static <V> com.google.common.util.concurrent.f<V> n(Throwable th) {
        return new o.a(th);
    }

    public static <V> ScheduledFuture<V> o(Throwable th) {
        return new o.b(th);
    }

    public static <V> com.google.common.util.concurrent.f<V> p(V v4) {
        return v4 == null ? o.a() : new o.c(v4);
    }

    public static <V> com.google.common.util.concurrent.f<V> q(final long j5, final ScheduledExecutorService scheduledExecutorService, final com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: A.m
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.d(fVar, scheduledExecutorService, j5, aVar);
            }
        });
    }

    public static <V> com.google.common.util.concurrent.f<V> r(final long j5, final ScheduledExecutorService scheduledExecutorService, final V v4, final boolean z4, final com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: A.h
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.a(fVar, scheduledExecutorService, v4, z4, j5, aVar);
            }
        });
    }

    public static <V> com.google.common.util.concurrent.f<V> s(final com.google.common.util.concurrent.f<V> fVar) {
        p062m0.h.g(fVar);
        return fVar.isDone() ? fVar : androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: A.l
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.c(fVar, aVar);
            }
        });
    }

    public static <V> void t(com.google.common.util.concurrent.f<V> fVar, androidx.concurrent.futures.c.a<V> aVar) {
        u(fVar, f30a, aVar, p122z.a.a());
    }

    public static <I, O> void u(com.google.common.util.concurrent.f<I> fVar, p051k.a<? super I, ? extends O> aVar, androidx.concurrent.futures.c.a<O> aVar2, Executor executor) {
        v(true, fVar, aVar, aVar2, executor);
    }

    private static <I, O> void v(boolean z4, com.google.common.util.concurrent.f<I> fVar, p051k.a<? super I, ? extends O> aVar, androidx.concurrent.futures.c.a<O> aVar2, Executor executor) {
        p062m0.h.g(fVar);
        p062m0.h.g(aVar);
        p062m0.h.g(aVar2);
        p062m0.h.g(executor);
        j(fVar, new c(aVar2, aVar), executor);
        if (z4) {
            aVar2.a(new d(fVar), p122z.a.a());
        }
    }

    public static <V> com.google.common.util.concurrent.f<List<V>> w(Collection<? extends com.google.common.util.concurrent.f<? extends V>> collection) {
        return new p(new ArrayList(collection), false, p122z.a.a());
    }

    public static <I, O> com.google.common.util.concurrent.f<O> x(com.google.common.util.concurrent.f<I> fVar, p051k.a<? super I, ? extends O> aVar, Executor executor) {
        p062m0.h.g(aVar);
        return y(fVar, new a(aVar), executor);
    }

    public static <I, O> com.google.common.util.concurrent.f<O> y(com.google.common.util.concurrent.f<I> fVar, A.a<? super I, ? extends O> aVar, Executor executor) {
        A.b bVar = new A.b(aVar, fVar);
        fVar.b(bVar, executor);
        return bVar;
    }

    public static <V> com.google.common.util.concurrent.f<Void> z(final com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: A.g
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return n.f(fVar, aVar);
            }
        });
    }

    /* JADX INFO: compiled from: Futures.java */
    class b implements p051k.a<Object, Object> {
        b() {
        }

        @Override // p051k.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
