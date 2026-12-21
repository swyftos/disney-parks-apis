package com.contentsquare.android.sdk;

import android.os.SystemClock;
import com.contentsquare.android.core.features.logging.Logger;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0126a1<T> {

    @NotNull
    public static final Logger f = new Logger("DeferredResult");

    @NotNull
    public final V6 a;

    @NotNull
    public final Logger b;

    @NotNull
    public final ArrayBlockingQueue<a<T>> c;

    @NotNull
    public final ReentrantLock d;

    @NotNull
    public final Condition e;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.a1$a */
    public static abstract class a<T> {

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.a1$a$a, reason: collision with other inner class name */
        public static final class C0033a<T> extends a<T> {

            @NotNull
            public final String a;

            public C0033a(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "message");
                this.a = str;
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.a1$a$b */
        public static final class b<T> extends a<T> {
            public final T a;

            public b(T t) {
                this.a = t;
            }
        }
    }

    public C0126a1() {
        V6 v6 = new V6();
        Logger logger = f;
        Intrinsics.checkNotNullParameter(v6, "systemClockInstantiable");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = v6;
        this.b = logger;
        this.c = new ArrayBlockingQueue<>(1, true);
        ReentrantLock reentrantLock = new ReentrantLock(true);
        this.d = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "lock.newCondition()");
        this.e = conditionNewCondition;
    }

    @Nullable
    public final Object a() {
        T t;
        this.d.lock();
        try {
            this.a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime + 1000;
            while (this.c.peek() == null && jElapsedRealtime <= j) {
                try {
                    this.e.await(j - jElapsedRealtime, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    this.b.e(e, "await has been interrupted");
                }
                this.a.getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            a<T> aVarPeek = this.c.peek();
            if (aVarPeek instanceof a.b) {
                t = ((a.b) aVarPeek).a;
            } else {
                if (aVarPeek instanceof a.C0033a) {
                    this.b.w(((a.C0033a) aVarPeek).a);
                } else {
                    if (aVarPeek != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.b.w("Operation timed out: no result has been set within 1000ms");
                }
                t = null;
            }
            this.d.unlock();
            return t;
        } catch (Throwable th) {
            this.d.unlock();
            throw th;
        }
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.d.lock();
        try {
            if (this.c.offer(new a.C0033a(str))) {
                this.e.signal();
            }
        } finally {
            this.d.unlock();
        }
    }

    public final void a(T t) {
        this.d.lock();
        try {
            if (this.c.offer(new a.b(t))) {
                this.e.signal();
            }
        } finally {
            this.d.unlock();
        }
    }
}
