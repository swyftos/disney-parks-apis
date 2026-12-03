package A;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p098u.O;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class o<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static class a<V> extends o<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f37a;

        a(Throwable th) {
            this.f37a = th;
        }

        @Override // A.o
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
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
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

        c(V v4) {
            this.f39a = v4;
        }

        @Override // A.o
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

    public void b(Runnable runnable, Executor executor) {
        p062m0.h.g(runnable);
        p062m0.h.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            O.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e5);
        }
    }

    public boolean cancel(boolean z4) {
        return false;
    }

    public abstract V get() throws ExecutionException;

    public V get(long j5, TimeUnit timeUnit) throws ExecutionException {
        p062m0.h.g(timeUnit);
        return get();
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return true;
    }
}
