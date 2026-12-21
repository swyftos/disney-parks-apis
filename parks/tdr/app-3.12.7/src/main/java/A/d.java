package A;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: FutureChain.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<V> f7a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.concurrent.futures.c.a<V> f8b;

    /* JADX INFO: compiled from: FutureChain.java */
    class a implements androidx.concurrent.futures.c.InterfaceC0199c<V> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0199c
        public Object a(androidx.concurrent.futures.c.a<V> aVar) {
            p146l0.h.j(d.this.f8b == null, "The result can only set once!");
            d.this.f8b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    d(com.google.common.util.concurrent.f<V> fVar) {
        this.f7a = (com.google.common.util.concurrent.f) p146l0.h.g(fVar);
    }

    public static <V> d<V> a(com.google.common.util.concurrent.f<V> fVar) {
        return fVar instanceof d ? (d) fVar : new d<>(fVar);
    }

    boolean b(V v10) {
        androidx.concurrent.futures.c.a<V> aVar = this.f8b;
        if (aVar != null) {
            return aVar.c(v10);
        }
        return false;
    }

    boolean c(Throwable th) {
        androidx.concurrent.futures.c.a<V> aVar = this.f8b;
        if (aVar != null) {
            return aVar.f(th);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f7a.cancel(z10);
    }

    public final <T> d<T> d(p131k.a<? super V, T> aVar, Executor executor) {
        return (d) n.x(this, aVar, executor);
    }

    public final <T> d<T> e(A.a<? super V, T> aVar, Executor executor) {
        return (d) n.y(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return this.f7a.get();
    }

    @Override // com.google.common.util.concurrent.f
    public void i(Runnable runnable, Executor executor) {
        this.f7a.i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f7a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f7a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f7a.get(j10, timeUnit);
    }

    d() {
        this.f7a = androidx.concurrent.futures.c.a(new a());
    }
}
