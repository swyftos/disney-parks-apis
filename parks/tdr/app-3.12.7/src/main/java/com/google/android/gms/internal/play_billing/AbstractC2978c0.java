package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC2978c0<V> extends AbstractC3092z0 implements InterfaceFutureC3057s0<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Object f29081d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final C3052r0 f29082e = new C3052r0(W.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final boolean f29083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final X f29084g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f29085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile U f29086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile C2973b0 f29087c;

    static {
        boolean z10;
        Throwable th;
        Throwable th2;
        X z11;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f29083f = z10;
        String property = System.getProperty("java.runtime.name", "");
        C3003h0 c3003h0 = null;
        if (property == null || property.contains("Android")) {
            try {
                z11 = new C2968a0(c3003h0);
            } catch (Error | Exception e10) {
                try {
                    z11 = new Y(c3003h0);
                    th = null;
                    th2 = e10;
                } catch (Error | Exception e11) {
                    th = e11;
                    th2 = e10;
                    z11 = new Z(c3003h0);
                }
            }
        } else {
            try {
                z11 = new Y(c3003h0);
            } catch (NoClassDefFoundError unused2) {
                z11 = new Z(c3003h0);
            }
        }
        th = null;
        th2 = null;
        f29084g = z11;
        if (th != null) {
            C3052r0 c3052r0 = f29082e;
            Logger loggerA = c3052r0.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c3052r0.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    AbstractC2978c0() {
    }

    private final void b(C2973b0 c2973b0) {
        c2973b0.f29075a = null;
        while (true) {
            C2973b0 c2973b1 = this.f29087c;
            if (c2973b1 != C2973b0.f29074c) {
                C2973b0 c2973b2 = null;
                while (c2973b1 != null) {
                    C2973b0 c2973b3 = c2973b1.f29076b;
                    if (c2973b1.f29075a != null) {
                        c2973b2 = c2973b1;
                    } else if (c2973b2 != null) {
                        c2973b2.f29076b = c2973b3;
                        if (c2973b2.f29075a == null) {
                        }
                    } else if (!f29084g.g(this, c2973b1, c2973b3)) {
                    }
                    c2973b1 = c2973b3;
                }
                return;
            }
            return;
        }
    }

    static boolean j(AbstractC2978c0 abstractC2978c0, Object obj, Object obj2) {
        return f29084g.f(abstractC2978c0, obj, obj2);
    }

    final U c(U u10) {
        return f29084g.a(this, u10);
    }

    final Object d() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f29085a;
        if ((obj2 != null) && W.q(obj2)) {
            return W.m(obj2);
        }
        C2973b0 c2973b0 = this.f29087c;
        if (c2973b0 != C2973b0.f29074c) {
            C2973b0 c2973b1 = new C2973b0();
            do {
                X x10 = f29084g;
                x10.c(c2973b1, c2973b0);
                if (x10.g(this, c2973b0, c2973b1)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            b(c2973b1);
                            throw new InterruptedException();
                        }
                        obj = this.f29085a;
                    } while (!((obj != null) & W.q(obj)));
                    return W.m(obj);
                }
                c2973b0 = this.f29087c;
            } while (c2973b0 != C2973b0.f29074c);
        }
        Object obj3 = this.f29085a;
        Objects.requireNonNull(obj3);
        return W.m(obj3);
    }

    final Object e(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f29085a;
        boolean z10 = true;
        if ((obj != null) && W.q(obj)) {
            return W.m(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2973b0 c2973b0 = this.f29087c;
            if (c2973b0 != C2973b0.f29074c) {
                C2973b0 c2973b1 = new C2973b0();
                while (true) {
                    X x10 = f29084g;
                    x10.c(c2973b1, c2973b0);
                    if (x10.g(this, c2973b0, c2973b1)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                b(c2973b1);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f29085a;
                            if ((obj2 != null) && W.q(obj2)) {
                                return W.m(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        b(c2973b1);
                        break;
                    }
                    c2973b0 = this.f29087c;
                    if (c2973b0 == C2973b0.f29074c) {
                    }
                }
            }
            Object obj3 = this.f29085a;
            Objects.requireNonNull(obj3);
            return W.m(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f29085a;
            if ((obj4 != null) && W.q(obj4)) {
                return W.m(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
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

    final void g() {
        for (C2973b0 c2973b0B = f29084g.b(this, C2973b0.f29074c); c2973b0B != null; c2973b0B = c2973b0B.f29076b) {
            Thread thread = c2973b0B.f29075a;
            if (thread != null) {
                c2973b0B.f29075a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    final boolean h(U u10, U u11) {
        return f29084g.e(this, u10, u11);
    }
}
