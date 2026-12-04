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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class AbstractC1189c0<V> extends AbstractC1303z0 implements InterfaceFutureC1268s0<V> {
    static final Object d = new Object();
    static final C1263r0 e = new C1263r0(W.class);
    static final boolean f;
    private static final X g;
    volatile Object a;
    volatile U b;
    volatile C1184b0 c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        X z2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        C1214h0 c1214h0 = null;
        if (property == null || property.contains("Android")) {
            try {
                z2 = new C1179a0(c1214h0);
            } catch (Error | Exception e2) {
                try {
                    z2 = new Y(c1214h0);
                    th = null;
                    th2 = e2;
                } catch (Error | Exception e3) {
                    th = e3;
                    th2 = e2;
                    z2 = new Z(c1214h0);
                }
            }
        } else {
            try {
                z2 = new Y(c1214h0);
            } catch (NoClassDefFoundError unused2) {
                z2 = new Z(c1214h0);
            }
        }
        th = null;
        th2 = null;
        g = z2;
        if (th != null) {
            C1263r0 c1263r0 = e;
            Logger loggerA = c1263r0.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c1263r0.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    AbstractC1189c0() {
    }

    private final void c(C1184b0 c1184b0) {
        c1184b0.a = null;
        while (true) {
            C1184b0 c1184b1 = this.c;
            if (c1184b1 != C1184b0.c) {
                C1184b0 c1184b2 = null;
                while (c1184b1 != null) {
                    C1184b0 c1184b3 = c1184b1.b;
                    if (c1184b1.a != null) {
                        c1184b2 = c1184b1;
                    } else if (c1184b2 != null) {
                        c1184b2.b = c1184b3;
                        if (c1184b2.a == null) {
                        }
                    } else if (!g.g(this, c1184b1, c1184b3)) {
                    }
                    c1184b1 = c1184b3;
                }
                return;
            }
            return;
        }
    }

    static boolean j(AbstractC1189c0 abstractC1189c0, Object obj, Object obj2) {
        return g.f(abstractC1189c0, obj, obj2);
    }

    final U d(U u) {
        return g.a(this, u);
    }

    final Object e() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.a;
        if ((obj2 != null) && W.q(obj2)) {
            return W.m(obj2);
        }
        C1184b0 c1184b0 = this.c;
        if (c1184b0 != C1184b0.c) {
            C1184b0 c1184b1 = new C1184b0();
            do {
                X x = g;
                x.c(c1184b1, c1184b0);
                if (x.g(this, c1184b0, c1184b1)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            c(c1184b1);
                            throw new InterruptedException();
                        }
                        obj = this.a;
                    } while (!((obj != null) & W.q(obj)));
                    return W.m(obj);
                }
                c1184b0 = this.c;
            } while (c1184b0 != C1184b0.c);
        }
        Object obj3 = this.a;
        Objects.requireNonNull(obj3);
        return W.m(obj3);
    }

    final Object f(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        boolean z = true;
        if ((obj != null) && W.q(obj)) {
            return W.m(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1184b0 c1184b0 = this.c;
            if (c1184b0 != C1184b0.c) {
                C1184b0 c1184b1 = new C1184b0();
                while (true) {
                    X x = g;
                    x.c(c1184b1, c1184b0);
                    if (x.g(this, c1184b0, c1184b1)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(c1184b1);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && W.q(obj2)) {
                                return W.m(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(c1184b1);
                        break;
                    }
                    c1184b0 = this.c;
                    if (c1184b0 == C1184b0.c) {
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return W.m(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.a;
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

    final void h() {
        for (C1184b0 c1184b0B = g.b(this, C1184b0.c); c1184b0B != null; c1184b0B = c1184b0B.b) {
            Thread thread = c1184b0B.a;
            if (thread != null) {
                c1184b0B.a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    final boolean i(U u, U u2) {
        return g.e(this, u, u2);
    }
}
