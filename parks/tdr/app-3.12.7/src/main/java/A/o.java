package A;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p261u.O;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class o<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static class a<V> extends o<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f37a;

        a(Throwable th) {
            this.f37a = th;
        }

        @Override // A.o, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f37a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f37a + "]]";
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        b(Throwable th) {
            super(th);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class c<V> extends o<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final o<Object> f38b = new c(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final V f39a;

        c(V v10) {
            this.f39a = v10;
        }

        @Override // A.o, java.util.concurrent.Future
        public V get() {
            return this.f39a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f39a + "]]";
        }
    }

    o() {
    }

    public static <V> com.google.common.util.concurrent.f<V> a() {
        return c.f38b;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract V get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException {
        p146l0.h.g(timeUnit);
        return get();
    }

    @Override // com.google.common.util.concurrent.f
    public void i(Runnable runnable, Executor executor) {
        p146l0.h.g(runnable);
        p146l0.h.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            O.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
