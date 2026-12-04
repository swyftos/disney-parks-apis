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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class W<V> extends AbstractC1189c0<V> {
    protected W() {
    }

    static Object m(Object obj) throws ExecutionException {
        if (obj instanceof Q) {
            Throwable th = ((Q) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof T)) {
            if (obj == AbstractC1189c0.d) {
                return null;
            }
            return obj;
        }
        Throwable th2 = ((T) obj).a;
        if (th2 != null) {
            throw new ExecutionException(th2);
        }
        AbstractC1189c0.e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(T.c.a);
    }

    static boolean q(Object obj) {
        return !(obj instanceof S);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object t(InterfaceFutureC1268s0 interfaceFutureC1268s0) {
        Throwable thA;
        if (interfaceFutureC1268s0 instanceof V) {
            Object q = ((W) interfaceFutureC1268s0).a;
            if (q instanceof Q) {
                Q q2 = (Q) q;
                if (q2.a) {
                    Throwable th = q2.b;
                    q = th != null ? new Q(false, th) : Q.d;
                }
            }
            Objects.requireNonNull(q);
            return q;
        }
        if ((interfaceFutureC1268s0 instanceof AbstractC1303z0) && (thA = ((AbstractC1303z0) interfaceFutureC1268s0).a()) != null) {
            return new T(thA);
        }
        boolean zIsCancelled = interfaceFutureC1268s0.isCancelled();
        if ((!AbstractC1189c0.f) && zIsCancelled) {
            Q q3 = Q.d;
            Objects.requireNonNull(q3);
            return q3;
        }
        try {
            Object objU = u(interfaceFutureC1268s0);
            if (!zIsCancelled) {
                return objU == null ? AbstractC1189c0.d : objU;
            }
            return new Q(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(interfaceFutureC1268s0)));
        } catch (Error | Exception e) {
            return new T(e);
        } catch (CancellationException e2) {
            return !zIsCancelled ? new T(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC1268s0)), e2)) : new Q(false, e2);
        } catch (ExecutionException e3) {
            return zIsCancelled ? new Q(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC1268s0)), e3)) : new T(e3.getCause());
        }
    }

    private static Object u(Future future) throws ExecutionException {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private final void v(StringBuilder sb) {
        try {
            Object objU = u(this);
            sb.append("SUCCESS, result=[");
            if (objU == null) {
                sb.append("null");
            } else if (objU == this) {
                sb.append("this future");
            } else {
                sb.append(objU.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objU)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(W w, boolean z) {
        U u = null;
        while (true) {
            w.h();
            w.p();
            U u2 = u;
            U uD = w.d(U.d);
            U u3 = u2;
            while (uD != null) {
                U u9 = uD.c;
                uD.c = u3;
                u3 = uD;
                uD = u9;
            }
            while (u3 != null) {
                Runnable runnable = u3.a;
                U u10 = u3.c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof S) {
                    S s = (S) runnable2;
                    w = s.a;
                    if (w.a == s && AbstractC1189c0.j(w, s, t(s.b))) {
                        u = u10;
                    }
                } else {
                    Executor executor = u3.b;
                    Objects.requireNonNull(executor);
                    x(runnable2, executor);
                }
                u3 = u10;
            }
            return;
        }
    }

    private static void x(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            AbstractC1189c0.e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1303z0
    protected final Throwable a() {
        if (!(this instanceof V)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof T) {
            return ((T) obj).a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Q q;
        Object obj = this.a;
        if (!(obj instanceof S) && !(obj == null)) {
            return false;
        }
        if (AbstractC1189c0.f) {
            q = new Q(z, new CancellationException("Future.cancel() was called."));
        } else {
            q = z ? Q.c : Q.d;
            Objects.requireNonNull(q);
        }
        boolean z2 = false;
        while (true) {
            if (AbstractC1189c0.j(this, obj, q)) {
                w(this, z);
                if (obj instanceof S) {
                    InterfaceFutureC1268s0<? extends V> interfaceFutureC1268s0 = ((S) obj).b;
                    if (interfaceFutureC1268s0 instanceof V) {
                        this = (W) interfaceFutureC1268s0;
                        obj = this.a;
                        if (!(obj == null) && !(obj instanceof S)) {
                            return true;
                        }
                        z2 = true;
                    } else {
                        interfaceFutureC1268s0.cancel(z);
                    }
                }
                return true;
            }
            obj = this.a;
            if (q(obj)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return e();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof Q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & q(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1268s0
    public final void l(Runnable runnable, Executor executor) {
        U u;
        C1238m.c(executor, "Executor was null.");
        if (!isDone() && (u = this.b) != U.d) {
            U u2 = new U(runnable, executor);
            do {
                u2.c = u;
                if (i(u, u2)) {
                    return;
                } else {
                    u = this.b;
                }
            } while (u != U.d);
        }
        x(runnable, executor);
    }

    protected String n() {
        throw null;
    }

    protected final boolean r(Throwable th) {
        if (!AbstractC1189c0.j(this, null, new T(th))) {
            return false;
        }
        w(this, false);
        return true;
    }

    protected final boolean s(InterfaceFutureC1268s0 interfaceFutureC1268s0) {
        T t;
        Object obj = this.a;
        if (obj == null) {
            if (interfaceFutureC1268s0.isDone()) {
                if (!AbstractC1189c0.j(this, null, t(interfaceFutureC1268s0))) {
                    return false;
                }
                w(this, false);
                return true;
            }
            S s = new S(this, interfaceFutureC1268s0);
            if (AbstractC1189c0.j(this, null, s)) {
                try {
                    interfaceFutureC1268s0.l(s, EnumC1219i0.INSTANCE);
                } catch (Throwable th) {
                    try {
                        t = new T(th);
                    } catch (Error | Exception unused) {
                        t = T.b;
                    }
                    AbstractC1189c0.j(this, s, t);
                }
                return true;
            }
            obj = this.a;
        }
        if (obj instanceof Q) {
            interfaceFutureC1268s0.cancel(((Q) obj).a);
        }
        return false;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof Q) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            v(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof S) {
                sb.append(", setFuture=[");
                InterfaceFutureC1268s0<? extends V> interfaceFutureC1268s0 = ((S) obj).b;
                try {
                    if (interfaceFutureC1268s0 == this) {
                        sb.append("this future");
                    } else {
                        sb.append(interfaceFutureC1268s0);
                    }
                } catch (Throwable th) {
                    C1278u0.a(th);
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = n();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    C1278u0.a(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                v(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return f(j, timeUnit);
    }

    protected void p() {
    }
}
