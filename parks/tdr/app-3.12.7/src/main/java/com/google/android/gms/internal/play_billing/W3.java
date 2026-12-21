package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W3 implements InterfaceFutureC3057s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f28903d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f28904e = Logger.getLogger(W3.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final AbstractC3062t0 f28905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f28906g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f28907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile C3069u2 f28908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile U3 f28909c;

    static {
        AbstractC3062t0 t10;
        try {
            t10 = new C3075v3(AtomicReferenceFieldUpdater.newUpdater(U3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(U3.class, U3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(W3.class, U3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(W3.class, C3069u2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(W3.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            t10 = new T3();
        }
        Throwable th2 = th;
        f28905f = t10;
        if (th2 != null) {
            f28904e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f28906g = new Object();
    }

    protected W3() {
    }

    static void b(W3 w10) {
        U3 u10;
        AbstractC3062t0 abstractC3062t0;
        C3069u2 c3069u2;
        do {
            u10 = w10.f28909c;
            abstractC3062t0 = f28905f;
        } while (!abstractC3062t0.e(w10, u10, U3.f28896c));
        while (u10 != null) {
            Thread thread = u10.f28897a;
            if (thread != null) {
                u10.f28897a = null;
                LockSupport.unpark(thread);
            }
            u10 = u10.f28898b;
        }
        do {
            c3069u2 = w10.f28908b;
        } while (!abstractC3062t0.c(w10, c3069u2, C3069u2.f29201d));
        C3069u2 c3069u3 = null;
        while (c3069u2 != null) {
            C3069u2 c3069u4 = c3069u2.f29204c;
            c3069u2.f29204c = c3069u3;
            c3069u3 = c3069u2;
            c3069u2 = c3069u4;
        }
        while (c3069u3 != null) {
            Runnable runnable = c3069u3.f29202a;
            C3069u2 c3069u5 = c3069u3.f29204c;
            if (runnable instanceof S3) {
                W3 w11 = ((S3) runnable).f28880a;
                throw null;
            }
            e(runnable, c3069u3.f29203b);
            c3069u3 = c3069u5;
        }
    }

    private final void d(StringBuilder sb2) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    v10 = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        sb2.append(v10 == this ? "this future" : String.valueOf(v10));
        sb2.append("]");
    }

    private static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f28904e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    private final void f(U3 u10) {
        u10.f28897a = null;
        while (true) {
            U3 u11 = this.f28909c;
            if (u11 != U3.f28896c) {
                U3 u12 = null;
                while (u11 != null) {
                    U3 u13 = u11.f28898b;
                    if (u11.f28897a != null) {
                        u12 = u11;
                    } else if (u12 != null) {
                        u12.f28898b = u13;
                        if (u12.f28897a == null) {
                        }
                    } else if (!f28905f.e(this, u11, u13)) {
                    }
                    u11 = u13;
                }
                return;
            }
            return;
        }
    }

    private static final Object g(Object obj) throws ExecutionException {
        if (obj instanceof U0) {
            Throwable th = ((U0) obj).f28892a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof T1) {
            throw new ExecutionException(((T1) obj).f28885a);
        }
        if (obj == f28906g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String a() {
        Object obj = this.f28907a;
        if (obj instanceof S3) {
            InterfaceFutureC3057s0 interfaceFutureC3057s0 = ((S3) obj).f28881b;
            return "setFuture=[null]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean c(Object obj) {
        if (obj == null) {
            obj = f28906g;
        }
        if (!f28905f.d(this, null, obj)) {
            return false;
        }
        b(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        U0 u10;
        Object obj = this.f28907a;
        if ((obj instanceof S3) | (obj == null)) {
            if (f28903d) {
                u10 = new U0(z10, new CancellationException("Future.cancel() was called."));
            } else {
                u10 = z10 ? U0.f28890b : U0.f28891c;
            }
            while (!f28905f.d(this, obj, u10)) {
                obj = this.f28907a;
                if (!(obj instanceof S3)) {
                }
            }
            b(this);
            if (!(obj instanceof S3)) {
                return true;
            }
            InterfaceFutureC3057s0 interfaceFutureC3057s0 = ((S3) obj).f28881b;
            throw null;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f28907a;
        if ((obj2 != null) && (!(obj2 instanceof S3))) {
            return g(obj2);
        }
        U3 u10 = this.f28909c;
        U3 u11 = U3.f28896c;
        if (u10 != u11) {
            U3 u12 = new U3();
            do {
                AbstractC3062t0 abstractC3062t0 = f28905f;
                abstractC3062t0.a(u12, u10);
                if (abstractC3062t0.e(this, u10, u12)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            f(u12);
                            throw new InterruptedException();
                        }
                        obj = this.f28907a;
                    } while (!((obj != null) & (!(obj instanceof S3))));
                    return g(obj);
                }
                u10 = this.f28909c;
            } while (u10 != u11);
        }
        return g(this.f28907a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f28907a instanceof U0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f28907a;
        return (obj != null) & (!(obj instanceof S3));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC3057s0
    public final void l(Runnable runnable, Executor executor) {
        executor.getClass();
        C3069u2 c3069u2 = this.f28908b;
        C3069u2 c3069u3 = C3069u2.f29201d;
        if (c3069u2 != c3069u3) {
            C3069u2 c3069u4 = new C3069u2(runnable, executor);
            do {
                c3069u4.f29204c = c3069u2;
                if (f28905f.c(this, c3069u2, c3069u4)) {
                    return;
                } else {
                    c3069u2 = this.f28908b;
                }
            } while (c3069u2 != c3069u3);
        }
        e(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f28907a instanceof U0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            d(sb2);
        } else {
            try {
                strConcat = a();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strConcat);
                sb2.append("]");
            } else if (isDone()) {
                d(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z10;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f28907a;
            if ((obj != null) & (!(obj instanceof S3))) {
                return g(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                U3 u10 = this.f28909c;
                U3 u11 = U3.f28896c;
                if (u10 != u11) {
                    U3 u12 = new U3();
                    z10 = true;
                    while (true) {
                        AbstractC3062t0 abstractC3062t0 = f28905f;
                        abstractC3062t0.a(u12, u10);
                        if (abstractC3062t0.e(this, u10, u12)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f28907a;
                                    if ((obj2 != null) & (!(obj2 instanceof S3))) {
                                        return g(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    f(u12);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            f(u12);
                            break;
                        }
                        u10 = this.f28909c;
                        if (u10 == u11) {
                        }
                    }
                }
                return g(this.f28907a);
            }
            z10 = true;
            while (nanos > 0) {
                Object obj3 = this.f28907a;
                if ((obj3 != null ? z10 : false) & (!(obj3 instanceof S3))) {
                    return g(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j11 = -nanos;
                long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
                long nanos2 = j11 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z10 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z10) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z10) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }
}
