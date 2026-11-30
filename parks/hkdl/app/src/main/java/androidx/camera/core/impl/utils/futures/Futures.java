package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class Futures {
    private static final q.a<?, ?> IDENTITY_FUNCTION = new q.a<Object, Object>() { // from class: androidx.camera.core.impl.utils.futures.Futures.2
        @Override // q.a
        public Object apply(Object obj) {
            return obj;
        }
    };

    private static final class CallbackListener<V> implements Runnable {
        final FutureCallback<? super V> mCallback;
        final Future<V> mFuture;

        CallbackListener(Future<V> future, FutureCallback<? super V> futureCallback) {
            this.mFuture = future;
            this.mCallback = futureCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mCallback.onSuccess(Futures.getDone(this.mFuture));
            } catch (Error | RuntimeException e7) {
                this.mCallback.onFailure(e7);
            } catch (ExecutionException e8) {
                this.mCallback.onFailure(e8.getCause());
            }
        }

        public String toString() {
            return CallbackListener.class.getSimpleName() + "," + this.mCallback;
        }
    }

    private Futures() {
    }

    public static /* synthetic */ Object a(p pVar, c.a aVar) {
        propagateTransform(false, pVar, IDENTITY_FUNCTION, aVar, CameraXExecutors.directExecutor());
        return "nonCancellationPropagating[" + pVar + "]";
    }

    public static <V> void addCallback(p<V> pVar, FutureCallback<? super V> futureCallback, Executor executor) {
        j.j(futureCallback);
        pVar.addListener(new CallbackListener(pVar, futureCallback), executor);
    }

    public static <V> p<List<V>> allAsList(Collection<? extends p<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.directExecutor());
    }

    public static <V> V getDone(Future<V> future) throws ExecutionException {
        j.m(future.isDone(), "Future was expected to be done, " + future);
        return (V) getUninterruptibly(future);
    }

    public static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v6;
        boolean z6 = false;
        while (true) {
            try {
                v6 = future.get();
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        return v6;
    }

    public static <V> p<V> immediateFailedFuture(Throwable th) {
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(Throwable th) {
        return new ImmediateFuture.ImmediateFailedScheduledFuture(th);
    }

    public static <V> p<V> immediateFuture(V v6) {
        return v6 == null ? ImmediateFuture.nullFuture() : new ImmediateFuture.ImmediateSuccessfulFuture(v6);
    }

    public static <V> p<V> nonCancellationPropagating(final p<V> pVar) {
        j.j(pVar);
        return pVar.isDone() ? pVar : c.a(new c.InterfaceC0086c() { // from class: androidx.camera.core.impl.utils.futures.a
            @Override // androidx.concurrent.futures.c.InterfaceC0086c
            public final Object attachCompleter(c.a aVar) {
                return Futures.a(pVar, aVar);
            }
        });
    }

    public static <V> void propagate(p<V> pVar, c.a<V> aVar) {
        propagateTransform(pVar, IDENTITY_FUNCTION, aVar, CameraXExecutors.directExecutor());
    }

    public static <I, O> void propagateTransform(p<I> pVar, q.a<? super I, ? extends O> aVar, c.a<O> aVar2, Executor executor) {
        propagateTransform(true, pVar, aVar, aVar2, executor);
    }

    public static <V> p<List<V>> successfulAsList(Collection<? extends p<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), false, CameraXExecutors.directExecutor());
    }

    public static <I, O> p<O> transform(p<I> pVar, final q.a<? super I, ? extends O> aVar, Executor executor) {
        j.j(aVar);
        return transformAsync(pVar, new AsyncFunction<I, O>() { // from class: androidx.camera.core.impl.utils.futures.Futures.1
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public p<O> apply(I i6) {
                return Futures.immediateFuture(aVar.apply(i6));
            }
        }, executor);
    }

    public static <I, O> p<O> transformAsync(p<I> pVar, AsyncFunction<? super I, ? extends O> asyncFunction, Executor executor) {
        ChainingListenableFuture chainingListenableFuture = new ChainingListenableFuture(asyncFunction, pVar);
        pVar.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    private static <I, O> void propagateTransform(boolean z6, final p<I> pVar, final q.a<? super I, ? extends O> aVar, final c.a<O> aVar2, Executor executor) {
        j.j(pVar);
        j.j(aVar);
        j.j(aVar2);
        j.j(executor);
        addCallback(pVar, new FutureCallback<I>() { // from class: androidx.camera.core.impl.utils.futures.Futures.3
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th) {
                aVar2.f(th);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(I i6) {
                try {
                    aVar2.c(aVar.apply(i6));
                } catch (Throwable th) {
                    aVar2.f(th);
                }
            }
        }, executor);
        if (z6) {
            aVar2.a(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.Futures.4
                @Override // java.lang.Runnable
                public void run() {
                    pVar.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
    }
}
