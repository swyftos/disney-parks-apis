package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import com.google.common.util.concurrent.p;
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
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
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
            } catch (Error | RuntimeException e6) {
                this.mCallback.onFailure(e6);
            } catch (ExecutionException e7) {
                Throwable cause = e7.getCause();
                if (cause == null) {
                    this.mCallback.onFailure(e7);
                } else {
                    this.mCallback.onFailure(cause);
                }
            }
        }

        public String toString() {
            return CallbackListener.class.getSimpleName() + "," + this.mCallback;
        }
    }

    private Futures() {
    }

    public static /* synthetic */ Object a(final p pVar, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z5, long j6, final androidx.concurrent.futures.c.a aVar) {
        propagate(pVar, aVar);
        if (!pVar.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.f
                @Override // java.lang.Runnable
                public final void run() {
                    Futures.h(aVar, obj, z5, pVar);
                }
            }, j6, TimeUnit.MILLISECONDS);
            pVar.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.g
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
        return "TimeoutFuture[" + pVar + "]";
    }

    public static <V> void addCallback(p<V> pVar, FutureCallback<? super V> futureCallback, Executor executor) {
        j.j(futureCallback);
        pVar.addListener(new CallbackListener(pVar, futureCallback), executor);
    }

    public static <V> p<List<V>> allAsList(Collection<? extends p<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.directExecutor());
    }

    public static /* synthetic */ Object c(p pVar, androidx.concurrent.futures.c.a aVar) {
        propagateTransform(false, pVar, IDENTITY_FUNCTION, aVar, CameraXExecutors.directExecutor());
        return "nonCancellationPropagating[" + pVar + "]";
    }

    public static /* synthetic */ Object d(final p pVar, ScheduledExecutorService scheduledExecutorService, final long j6, final androidx.concurrent.futures.c.a aVar) {
        propagate(pVar, aVar);
        if (!pVar.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: androidx.camera.core.impl.utils.futures.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.f(new TimeoutException("Future[" + pVar + "] is not done within " + j6 + " ms.")));
                }
            }, j6, TimeUnit.MILLISECONDS);
            pVar.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.i
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
        return "TimeoutFuture[" + pVar + "]";
    }

    public static /* synthetic */ Object f(p pVar, final androidx.concurrent.futures.c.a aVar) {
        pVar.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.c
            @Override // java.lang.Runnable
            public final void run() {
                aVar.c(null);
            }
        }, CameraXExecutors.directExecutor());
        return "transformVoidFuture [" + pVar + "]";
    }

    public static <V> V getDone(Future<V> future) throws ExecutionException {
        j.m(future.isDone(), "Future was expected to be done, " + future);
        return (V) getUninterruptibly(future);
    }

    public static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v5;
        boolean z5 = false;
        while (true) {
            try {
                v5 = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return v5;
    }

    public static /* synthetic */ void h(androidx.concurrent.futures.c.a aVar, Object obj, boolean z5, p pVar) {
        aVar.c(obj);
        if (z5) {
            pVar.cancel(true);
        }
    }

    public static <V> p<V> immediateFailedFuture(Throwable th) {
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(Throwable th) {
        return new ImmediateFuture.ImmediateFailedScheduledFuture(th);
    }

    public static <V> p<V> immediateFuture(V v5) {
        return v5 == null ? ImmediateFuture.nullFuture() : new ImmediateFuture.ImmediateSuccessfulFuture(v5);
    }

    public static <V> p<V> makeTimeoutFuture(final long j6, final ScheduledExecutorService scheduledExecutorService, final p<V> pVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.utils.futures.a
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Futures.d(pVar, scheduledExecutorService, j6, aVar);
            }
        });
    }

    public static <V> p<V> nonCancellationPropagating(final p<V> pVar) {
        j.j(pVar);
        return pVar.isDone() ? pVar : androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.utils.futures.d
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Futures.c(pVar, aVar);
            }
        });
    }

    public static <V> void propagate(p<V> pVar, androidx.concurrent.futures.c.a<V> aVar) {
        propagateTransform(pVar, IDENTITY_FUNCTION, aVar, CameraXExecutors.directExecutor());
    }

    public static <I, O> void propagateTransform(p<I> pVar, q.a<? super I, ? extends O> aVar, androidx.concurrent.futures.c.a<O> aVar2, Executor executor) {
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

    public static <V> p<Void> transformAsyncOnCompletion(final p<V> pVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.utils.futures.b
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Futures.f(pVar, aVar);
            }
        });
    }

    public static <V> p<V> makeTimeoutFuture(final long j6, final ScheduledExecutorService scheduledExecutorService, final V v5, final boolean z5, final p<V> pVar) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.utils.futures.e
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Futures.a(pVar, scheduledExecutorService, v5, z5, j6, aVar);
            }
        });
    }

    private static <I, O> void propagateTransform(boolean z5, final p<I> pVar, final q.a<? super I, ? extends O> aVar, final androidx.concurrent.futures.c.a<O> aVar2, Executor executor) {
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
        if (z5) {
            aVar2.a(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.Futures.4
                @Override // java.lang.Runnable
                public void run() {
                    pVar.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
    }
}
