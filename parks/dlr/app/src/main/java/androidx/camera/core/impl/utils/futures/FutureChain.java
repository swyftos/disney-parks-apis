package androidx.camera.core.impl.utils.futures;

import com.google.common.util.concurrent.p;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class FutureChain<V> implements p<V> {
    androidx.concurrent.futures.c.a<V> mCompleter;
    private final p<V> mDelegate;

    FutureChain(p<V> pVar) {
        this.mDelegate = (p) j.j(pVar);
    }

    public static <V> FutureChain<V> from(p<V> pVar) {
        return pVar instanceof FutureChain ? (FutureChain) pVar : new FutureChain<>(pVar);
    }

    public final void addCallback(FutureCallback<? super V> futureCallback, Executor executor) {
        Futures.addCallback(this, futureCallback, executor);
    }

    public void addListener(Runnable runnable, Executor executor) {
        this.mDelegate.addListener(runnable, executor);
    }

    public boolean cancel(boolean z5) {
        return this.mDelegate.cancel(z5);
    }

    public V get() throws ExecutionException, InterruptedException {
        return (V) this.mDelegate.get();
    }

    public boolean isCancelled() {
        return this.mDelegate.isCancelled();
    }

    public boolean isDone() {
        return this.mDelegate.isDone();
    }

    boolean set(V v5) {
        androidx.concurrent.futures.c.a<V> aVar = this.mCompleter;
        if (aVar != null) {
            return aVar.c(v5);
        }
        return false;
    }

    boolean setException(Throwable th) {
        androidx.concurrent.futures.c.a<V> aVar = this.mCompleter;
        if (aVar != null) {
            return aVar.f(th);
        }
        return false;
    }

    public final <T> FutureChain<T> transform(q.a<? super V, T> aVar, Executor executor) {
        return (FutureChain) Futures.transform(this, aVar, executor);
    }

    public final <T> FutureChain<T> transformAsync(AsyncFunction<? super V, T> asyncFunction, Executor executor) {
        return (FutureChain) Futures.transformAsync(this, asyncFunction, executor);
    }

    public V get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (V) this.mDelegate.get(j6, timeUnit);
    }

    FutureChain() {
        this.mDelegate = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c<V>() { // from class: androidx.camera.core.impl.utils.futures.FutureChain.1
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public Object attachCompleter(androidx.concurrent.futures.c.a<V> aVar) {
                j.m(FutureChain.this.mCompleter == null, "The result can only set once!");
                FutureChain.this.mCompleter = aVar;
                return "FutureChain[" + FutureChain.this + "]";
            }
        });
    }
}
