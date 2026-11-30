package yj;

import android.os.SystemClock;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class hh<T> {
    public static final aj.c f = new aj.c("DeferredResult");
    public final e5 a;
    public final aj.c b;
    public final ArrayBlockingQueue<a<T>> c;
    public final ReentrantLock d;
    public final Condition e;

    public static abstract class a<T> {

        /* JADX INFO: renamed from: yj.hh$a$a, reason: collision with other inner class name */
        public static final class C0319a<T> extends a<T> {
            public final String a;

            public C0319a(String str) {
                Intrinsics.checkNotNullParameter(str, "message");
                this.a = str;
            }
        }

        public static final class b<T> extends a<T> {
            public final gn.c a;

            public b(gn.c cVar) {
                this.a = cVar;
            }
        }
    }

    public hh() {
        e5 e5Var = new e5();
        aj.c cVar = f;
        Intrinsics.checkNotNullParameter(e5Var, "systemClockInstantiable");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = e5Var;
        this.b = cVar;
        this.c = new ArrayBlockingQueue<>(1, true);
        ReentrantLock reentrantLock = new ReentrantLock(true);
        this.d = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "lock.newCondition()");
        this.e = conditionNewCondition;
    }

    public final Object a() {
        gn.c cVar;
        this.d.lock();
        try {
            this.a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime + 1000;
            while (this.c.peek() == null && jElapsedRealtime <= j) {
                try {
                    this.e.await(j - jElapsedRealtime, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    this.b.i(e, "await has been interrupted");
                }
                this.a.getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            a<T> aVarPeek = this.c.peek();
            if (aVarPeek instanceof a.b) {
                cVar = ((a.b) aVarPeek).a;
            } else {
                if (aVarPeek instanceof a.C0319a) {
                    this.b.l(((a.C0319a) aVarPeek).a);
                } else {
                    if (aVarPeek != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.b.l("Operation timed out: no result has been set within 1000ms");
                }
                cVar = null;
            }
            this.d.unlock();
            return cVar;
        } catch (Throwable th2) {
            this.d.unlock();
            throw th2;
        }
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.d.lock();
        try {
            if (this.c.offer(new a.C0319a(str))) {
                this.e.signal();
            }
        } finally {
            this.d.unlock();
        }
    }

    public final void c(gn.c cVar) {
        this.d.lock();
        try {
            if (this.c.offer(new a.b(cVar))) {
                this.e.signal();
            }
        } finally {
            this.d.unlock();
        }
    }
}
