package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class W<V> extends AbstractC2978c0<V> {
    protected W() {
    }

    static Object m(Object obj) throws ExecutionException {
        if (obj instanceof Q) {
            Throwable th = ((Q) obj).f28865b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof T)) {
            if (obj == AbstractC2978c0.f29081d) {
                return null;
            }
            return obj;
        }
        Throwable th2 = ((T) obj).f28884a;
        if (th2 != null) {
            throw new ExecutionException(th2);
        }
        AbstractC2978c0.f29082e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(T.f28883c.f28884a);
    }

    static boolean q(Object obj) {
        return !(obj instanceof S);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object t(InterfaceFutureC3057s0 interfaceFutureC3057s0) {
        Throwable thA;
        if (interfaceFutureC3057s0 instanceof V) {
            Object q10 = ((W) interfaceFutureC3057s0).f29085a;
            if (q10 instanceof Q) {
                Q q11 = (Q) q10;
                if (q11.f28864a) {
                    Throwable th = q11.f28865b;
                    q10 = th != null ? new Q(false, th) : Q.f28863d;
                }
            }
            Objects.requireNonNull(q10);
            return q10;
        }
        if ((interfaceFutureC3057s0 instanceof AbstractC3092z0) && (thA = ((AbstractC3092z0) interfaceFutureC3057s0).a()) != null) {
            return new T(thA);
        }
        boolean zIsCancelled = interfaceFutureC3057s0.isCancelled();
        if ((!AbstractC2978c0.f29083f) && zIsCancelled) {
            Q q12 = Q.f28863d;
            Objects.requireNonNull(q12);
            return q12;
        }
        try {
            Object objU = u(interfaceFutureC3057s0);
            if (!zIsCancelled) {
                return objU == null ? AbstractC2978c0.f29081d : objU;
            }
            return new Q(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(interfaceFutureC3057s0)));
        } catch (Error | Exception e10) {
            return new T(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new T(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC3057s0)), e11)) : new Q(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new Q(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC3057s0)), e12)) : new T(e12.getCause());
        }
    }

    private static Object u(Future future) throws ExecutionException {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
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
        return obj;
    }

    private final void v(StringBuilder sb2) {
        try {
            Object objU = u(this);
            sb2.append("SUCCESS, result=[");
            if (objU == null) {
                sb2.append("null");
            } else if (objU == this) {
                sb2.append("this future");
            } else {
                sb2.append(objU.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objU)));
            }
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(W w10, boolean z10) {
        U u10 = null;
        while (true) {
            w10.g();
            w10.p();
            U u11 = u10;
            U uC = w10.c(U.f28886d);
            U u12 = u11;
            while (uC != null) {
                U u13 = uC.f28889c;
                uC.f28889c = u12;
                u12 = uC;
                uC = u13;
            }
            while (u12 != null) {
                Runnable runnable = u12.f28887a;
                U u14 = u12.f28889c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof S) {
                    S s10 = (S) runnable2;
                    w10 = s10.f28873a;
                    if (w10.f29085a == s10 && AbstractC2978c0.j(w10, s10, t(s10.f28874b))) {
                        u10 = u14;
                    }
                } else {
                    Executor executor = u12.f28888b;
                    Objects.requireNonNull(executor);
                    x(runnable2, executor);
                }
                u12 = u14;
            }
            return;
        }
    }

    private static void x(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            AbstractC2978c0.f29082e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3092z0
    protected final Throwable a() {
        if (!(this instanceof V)) {
            return null;
        }
        Object obj = this.f29085a;
        if (obj instanceof T) {
            return ((T) obj).f28884a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        Q q10;
        Object obj = this.f29085a;
        if (!(obj instanceof S) && !(obj == null)) {
            return false;
        }
        if (AbstractC2978c0.f29083f) {
            q10 = new Q(z10, new CancellationException("Future.cancel() was called."));
        } else {
            q10 = z10 ? Q.f28862c : Q.f28863d;
            Objects.requireNonNull(q10);
        }
        boolean z11 = false;
        while (true) {
            if (AbstractC2978c0.j(this, obj, q10)) {
                w(this, z10);
                if (obj instanceof S) {
                    InterfaceFutureC3057s0<? extends V> interfaceFutureC3057s0 = ((S) obj).f28874b;
                    if (interfaceFutureC3057s0 instanceof V) {
                        this = (W) interfaceFutureC3057s0;
                        obj = this.f29085a;
                        if (!(obj == null) && !(obj instanceof S)) {
                            return true;
                        }
                        z11 = true;
                    } else {
                        interfaceFutureC3057s0.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f29085a;
            if (q(obj)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return d();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f29085a instanceof Q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f29085a;
        return (obj != null) & q(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC3057s0
    public final void l(Runnable runnable, Executor executor) {
        U u10;
        C3027m.c(executor, "Executor was null.");
        if (!isDone() && (u10 = this.f29086b) != U.f28886d) {
            U u11 = new U(runnable, executor);
            do {
                u11.f28889c = u10;
                if (h(u10, u11)) {
                    return;
                } else {
                    u10 = this.f29086b;
                }
            } while (u10 != U.f28886d);
        }
        x(runnable, executor);
    }

    protected String n() {
        throw null;
    }

    protected final boolean r(Throwable th) {
        if (!AbstractC2978c0.j(this, null, new T(th))) {
            return false;
        }
        w(this, false);
        return true;
    }

    protected final boolean s(InterfaceFutureC3057s0 interfaceFutureC3057s0) {
        T t10;
        Object obj = this.f29085a;
        if (obj == null) {
            if (interfaceFutureC3057s0.isDone()) {
                if (!AbstractC2978c0.j(this, null, t(interfaceFutureC3057s0))) {
                    return false;
                }
                w(this, false);
                return true;
            }
            S s10 = new S(this, interfaceFutureC3057s0);
            if (AbstractC2978c0.j(this, null, s10)) {
                try {
                    interfaceFutureC3057s0.l(s10, EnumC3008i0.INSTANCE);
                } catch (Throwable th) {
                    try {
                        t10 = new T(th);
                    } catch (Error | Exception unused) {
                        t10 = T.f28882b;
                    }
                    AbstractC2978c0.j(this, s10, t10);
                }
                return true;
            }
            obj = this.f29085a;
        }
        if (obj instanceof Q) {
            interfaceFutureC3057s0.cancel(((Q) obj).f28864a);
        }
        return false;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f29085a instanceof Q) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            v(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f29085a;
            if (obj instanceof S) {
                sb2.append(", setFuture=[");
                InterfaceFutureC3057s0<? extends V> interfaceFutureC3057s0 = ((S) obj).f28874b;
                try {
                    if (interfaceFutureC3057s0 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(interfaceFutureC3057s0);
                    }
                } catch (Throwable th) {
                    C3067u0.a(th);
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = n();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    C3067u0.a(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb2.append(", info=[");
                    sb2.append(strConcat);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                v(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return e(j10, timeUnit);
    }

    protected void p() {
    }
}
