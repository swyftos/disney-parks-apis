package A;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ChainingListenableFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b<I, O> extends d<O> implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private A.a<? super I, ? extends O> f0c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BlockingQueue<Boolean> f1d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CountDownLatch f2e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.common.util.concurrent.f<? extends I> f3f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile com.google.common.util.concurrent.f<? extends O> f4g;

    /* JADX INFO: compiled from: ChainingListenableFuture.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f5a;

        a(com.google.common.util.concurrent.f fVar) {
            this.f5a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        b.this.b(n.m(this.f5a));
                    } catch (CancellationException unused) {
                        b.this.cancel(false);
                    }
                } catch (ExecutionException e10) {
                    b.this.c(e10.getCause());
                }
            } finally {
                b.this.f4g = null;
            }
        }
    }

    b(A.a<? super I, ? extends O> aVar, com.google.common.util.concurrent.f<? extends I> fVar) {
        this.f0c = (A.a) p146l0.h.g(aVar);
        this.f3f = (com.google.common.util.concurrent.f) p146l0.h.g(fVar);
    }

    private void f(Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    private <E> void g(BlockingQueue<E> blockingQueue, E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E h(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z10 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }

    @Override // A.d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        g(this.f1d, Boolean.valueOf(z10));
        f(this.f3f, z10);
        f(this.f4g, z10);
        return true;
    }

    @Override // A.d, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            com.google.common.util.concurrent.f<? extends I> fVar = this.f3f;
            if (fVar != null) {
                fVar.get();
            }
            this.f2e.await();
            com.google.common.util.concurrent.f<? extends O> fVar2 = this.f4g;
            if (fVar2 != null) {
                fVar2.get();
            }
        }
        return (O) super.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [A.a<? super I, ? extends O>, com.google.common.util.concurrent.f<? extends I>] */
    /* JADX WARN: Type inference failed for: r4v0, types: [A.b, A.b<I, O>, A.d] */
    /* JADX WARN: Type inference failed for: r4v1, types: [A.b] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v3, types: [A.d] */
    /* JADX WARN: Type inference failed for: r4v4, types: [A.b] */
    /* JADX WARN: Type inference failed for: r4v6, types: [A.d] */
    /* JADX WARN: Type inference failed for: r4v7, types: [A.d] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r10;
        ?? r11 = (A.a<? super I, ? extends O>) null;
        try {
            try {
                com.google.common.util.concurrent.f<? extends O> fVarApply = this.f0c.apply(n.m(this.f3f));
                this.f4g = fVarApply;
                if (isCancelled()) {
                    fVarApply.cancel(((Boolean) h(this.f1d)).booleanValue());
                    this.f4g = null;
                } else {
                    fVarApply.i(new a(fVarApply), p326z.a.a());
                }
            } catch (UndeclaredThrowableException e10) {
                this.c(e10.getCause());
                r10 = this;
            } catch (Exception e11) {
                this.c(e11);
                r10 = this;
            } catch (Error e12) {
                this.c(e12);
                r10 = this;
            } finally {
                this.f0c = null;
                this.f3f = null;
                this.f2e.countDown();
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e13) {
            c(e13.getCause());
        }
    }

    @Override // A.d, java.util.concurrent.Future
    public O get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            com.google.common.util.concurrent.f<? extends I> fVar = this.f3f;
            if (fVar != null) {
                long jNanoTime = System.nanoTime();
                fVar.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f2e.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                com.google.common.util.concurrent.f<? extends O> fVar2 = this.f4g;
                if (fVar2 != null) {
                    fVar2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j10, timeUnit);
    }
}
