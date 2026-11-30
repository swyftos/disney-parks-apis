package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import com.google.common.util.concurrent.p;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class ChainingListenableFuture<I, O> extends FutureChain<O> implements Runnable {
    private AsyncFunction<? super I, ? extends O> mFunction;
    private p<? extends I> mInputFuture;
    private final BlockingQueue<Boolean> mMayInterruptIfRunningChannel = new LinkedBlockingQueue(1);
    private final CountDownLatch mOutputCreated = new CountDownLatch(1);
    volatile p<? extends O> mOutputFuture;

    ChainingListenableFuture(AsyncFunction<? super I, ? extends O> asyncFunction, p<? extends I> pVar) {
        this.mFunction = (AsyncFunction) j.j(asyncFunction);
        this.mInputFuture = (p) j.j(pVar);
    }

    private <E> void putUninterruptibly(BlockingQueue<E> blockingQueue, E e7) {
        boolean z6 = false;
        while (true) {
            try {
                blockingQueue.put(e7);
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
    }

    private <E> E takeUninterruptibly(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z6 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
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
        return eTake;
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain
    public boolean cancel(boolean z6) {
        if (!super.cancel(z6)) {
            return false;
        }
        putUninterruptibly(this.mMayInterruptIfRunningChannel, Boolean.valueOf(z6));
        cancel(this.mInputFuture, z6);
        cancel(this.mOutputFuture, z6);
        return true;
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            p<? extends I> pVar = this.mInputFuture;
            if (pVar != null) {
                pVar.get();
            }
            this.mOutputCreated.await();
            p<? extends O> pVar2 = this.mOutputFuture;
            if (pVar2 != null) {
                pVar2.get();
            }
        }
        return (O) super.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.camera.core.impl.utils.futures.ChainingListenableFuture, androidx.camera.core.impl.utils.futures.ChainingListenableFuture<I, O>, androidx.camera.core.impl.utils.futures.FutureChain] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.camera.core.impl.utils.futures.ChainingListenableFuture] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.camera.core.impl.utils.futures.FutureChain] */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.camera.core.impl.utils.futures.ChainingListenableFuture] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.camera.core.impl.utils.futures.FutureChain] */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.camera.core.impl.utils.futures.FutureChain] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r6;
        try {
            try {
                final p<? extends O> pVarApply = this.mFunction.apply(Futures.getUninterruptibly(this.mInputFuture));
                this.mOutputFuture = pVarApply;
                if (isCancelled()) {
                    pVarApply.cancel(((Boolean) takeUninterruptibly(this.mMayInterruptIfRunningChannel)).booleanValue());
                    this.mOutputFuture = null;
                } else {
                    pVarApply.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ChainingListenableFuture.1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r3v3, types: [androidx.camera.core.impl.utils.futures.ChainingListenableFuture] */
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                try {
                                    try {
                                        ChainingListenableFuture.this.set(Futures.getUninterruptibly(pVarApply));
                                    } catch (CancellationException unused) {
                                        ChainingListenableFuture.this.cancel(false);
                                    }
                                } catch (ExecutionException e7) {
                                    ChainingListenableFuture.this.setException(e7.getCause());
                                }
                            } finally {
                                ChainingListenableFuture.this.mOutputFuture = null;
                            }
                        }
                    }, CameraXExecutors.directExecutor());
                }
            } catch (UndeclaredThrowableException e7) {
                this.setException(e7.getCause());
                r6 = this;
            } catch (Exception e8) {
                this.setException(e8);
                r6 = this;
            } catch (Error e9) {
                this.setException(e9);
                r6 = this;
            } finally {
                this.mFunction = null;
                this.mInputFuture = null;
                this.mOutputCreated.countDown();
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e10) {
            setException(e10.getCause());
        }
    }

    private void cancel(Future<?> future, boolean z6) {
        if (future != null) {
            future.cancel(z6);
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain
    public O get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j6 = timeUnit2.convert(j6, timeUnit);
                timeUnit = timeUnit2;
            }
            p<? extends I> pVar = this.mInputFuture;
            if (pVar != null) {
                long jNanoTime = System.nanoTime();
                pVar.get(j6, timeUnit);
                j6 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.mOutputCreated.await(j6, timeUnit)) {
                j6 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                p<? extends O> pVar2 = this.mOutputFuture;
                if (pVar2 != null) {
                    pVar2.get(j6, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j6, timeUnit);
    }
}
