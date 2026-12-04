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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class W3 implements InterfaceFutureC1268s0 {
    static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger e = Logger.getLogger(W3.class.getName());
    static final AbstractC1273t0 f;
    private static final Object g;
    volatile Object a;
    volatile C1280u2 b;
    volatile U3 c;

    static {
        AbstractC1273t0 t3;
        try {
            t3 = new C1286v3(AtomicReferenceFieldUpdater.newUpdater(U3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(U3.class, U3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(W3.class, U3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(W3.class, C1280u2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(W3.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            t3 = new T3();
        }
        Throwable th2 = th;
        f = t3;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        g = new Object();
    }

    protected W3() {
    }

    static void c(W3 w3) {
        U3 u3;
        AbstractC1273t0 abstractC1273t0;
        C1280u2 c1280u2;
        do {
            u3 = w3.c;
            abstractC1273t0 = f;
        } while (!abstractC1273t0.e(w3, u3, U3.c));
        while (u3 != null) {
            Thread thread = u3.a;
            if (thread != null) {
                u3.a = null;
                LockSupport.unpark(thread);
            }
            u3 = u3.b;
        }
        do {
            c1280u2 = w3.b;
        } while (!abstractC1273t0.c(w3, c1280u2, C1280u2.d));
        C1280u2 c1280u3 = null;
        while (c1280u2 != null) {
            C1280u2 c1280u4 = c1280u2.c;
            c1280u2.c = c1280u3;
            c1280u3 = c1280u2;
            c1280u2 = c1280u4;
        }
        while (c1280u3 != null) {
            Runnable runnable = c1280u3.a;
            C1280u2 c1280u5 = c1280u3.c;
            if (runnable instanceof S3) {
                W3 w8 = ((S3) runnable).a;
                throw null;
            }
            f(runnable, c1280u3.b);
            c1280u3 = c1280u5;
        }
    }

    private final void e(StringBuilder sb) {
        V v;
        boolean z = false;
        while (true) {
            try {
                try {
                    v = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(v == this ? "this future" : String.valueOf(v));
        sb.append("]");
    }

    private static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e2);
        }
    }

    private final void g(U3 u3) {
        u3.a = null;
        while (true) {
            U3 u9 = this.c;
            if (u9 != U3.c) {
                U3 u10 = null;
                while (u9 != null) {
                    U3 u11 = u9.b;
                    if (u9.a != null) {
                        u10 = u9;
                    } else if (u10 != null) {
                        u10.b = u11;
                        if (u10.a == null) {
                        }
                    } else if (!f.e(this, u9, u11)) {
                    }
                    u9 = u11;
                }
                return;
            }
            return;
        }
    }

    private static final Object h(Object obj) throws ExecutionException {
        if (obj instanceof U0) {
            Throwable th = ((U0) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof T1) {
            throw new ExecutionException(((T1) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String a() {
        Object obj = this.a;
        if (obj instanceof S3) {
            InterfaceFutureC1268s0 interfaceFutureC1268s0 = ((S3) obj).b;
            return "setFuture=[null]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        U0 u0;
        Object obj = this.a;
        if ((obj instanceof S3) | (obj == null)) {
            if (d) {
                u0 = new U0(z, new CancellationException("Future.cancel() was called."));
            } else {
                u0 = z ? U0.b : U0.c;
            }
            while (!f.d(this, obj, u0)) {
                obj = this.a;
                if (!(obj instanceof S3)) {
                }
            }
            c(this);
            if (!(obj instanceof S3)) {
                return true;
            }
            InterfaceFutureC1268s0 interfaceFutureC1268s0 = ((S3) obj).b;
            throw null;
        }
        return false;
    }

    protected boolean d(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.d(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.a;
        if ((obj2 != null) && (!(obj2 instanceof S3))) {
            return h(obj2);
        }
        U3 u3 = this.c;
        U3 u9 = U3.c;
        if (u3 != u9) {
            U3 u10 = new U3();
            do {
                AbstractC1273t0 abstractC1273t0 = f;
                abstractC1273t0.a(u10, u3);
                if (abstractC1273t0.e(this, u3, u10)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            g(u10);
                            throw new InterruptedException();
                        }
                        obj = this.a;
                    } while (!((obj != null) & (!(obj instanceof S3))));
                    return h(obj);
                }
                u3 = this.c;
            } while (u3 != u9);
        }
        return h(this.a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof U0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & (!(obj instanceof S3));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1268s0
    public final void l(Runnable runnable, Executor executor) {
        executor.getClass();
        C1280u2 c1280u2 = this.b;
        C1280u2 c1280u3 = C1280u2.d;
        if (c1280u2 != c1280u3) {
            C1280u2 c1280u4 = new C1280u2(runnable, executor);
            do {
                c1280u4.c = c1280u2;
                if (f.c(this, c1280u2, c1280u4)) {
                    return;
                } else {
                    c1280u2 = this.b;
                }
            } while (c1280u2 != c1280u3);
        }
        f(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof U0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                strConcat = a();
            } catch (RuntimeException e2) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.a;
            if ((obj != null) & (!(obj instanceof S3))) {
                return h(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                U3 u3 = this.c;
                U3 u9 = U3.c;
                if (u3 != u9) {
                    U3 u10 = new U3();
                    z = true;
                    while (true) {
                        AbstractC1273t0 abstractC1273t0 = f;
                        abstractC1273t0.a(u10, u3);
                        if (abstractC1273t0.e(this, u3, u10)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if ((obj2 != null) & (!(obj2 instanceof S3))) {
                                        return h(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    g(u10);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(u10);
                            break;
                        }
                        u3 = this.c;
                        if (u3 == u9) {
                        }
                    }
                }
                return h(this.a);
            }
            z = true;
            while (nanos > 0) {
                Object obj3 = this.a;
                if ((obj3 != null ? z : false) & (!(obj3 instanceof S3))) {
                    return h(obj3);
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
            String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j2 = -nanos;
                long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z) {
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
