package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class je0 extends ru3 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(je0.class.getName());
    public static final vy4 f;
    public static final Object g;
    public volatile Object a;
    public volatile s26 b;
    public volatile m40 c;

    static {
        Throwable th;
        vy4 d9Var;
        Throwable th2 = null;
        try {
            d9Var = new vt();
            th = null;
        } catch (Throwable th3) {
            th = th3;
            try {
                d9Var = new n(AtomicReferenceFieldUpdater.newUpdater(m40.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(m40.class, m40.class, "b"), AtomicReferenceFieldUpdater.newUpdater(je0.class, m40.class, "c"), AtomicReferenceFieldUpdater.newUpdater(je0.class, s26.class, "b"), AtomicReferenceFieldUpdater.newUpdater(je0.class, Object.class, "a"));
            } catch (Throwable th4) {
                th2 = th4;
                d9Var = new d9();
            }
        }
        f = d9Var;
        if (th2 != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th);
            logger.log(level, "SafeAtomicHelper is broken!", th2);
        }
        g = new Object();
    }

    public static Object a(Object obj) throws ExecutionException {
        if (obj instanceof v85) {
            CancellationException cancellationException = ((v85) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof rs5) {
            throw new ExecutionException(((rs5) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static void d(je0 je0Var) {
        m40 m40Var;
        s26 s26Var;
        do {
            m40Var = je0Var.c;
        } while (!f.c(je0Var, m40Var, m40.c));
        while (m40Var != null) {
            Thread thread = m40Var.a;
            if (thread != null) {
                m40Var.a = null;
                LockSupport.unpark(thread);
            }
            m40Var = m40Var.b;
        }
        do {
            s26Var = je0Var.b;
        } while (!f.d(je0Var, s26Var));
        s26 s26Var2 = null;
        while (s26Var != null) {
            s26 s26Var3 = s26Var.a;
            s26Var.a = s26Var2;
            s26Var2 = s26Var;
            s26Var = s26Var3;
        }
        while (s26Var2 != null) {
            s26Var2 = s26Var2.a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e2);
            }
        }
    }

    public void b() {
    }

    public final void c(m40 m40Var) {
        m40Var.a = null;
        while (true) {
            m40 m40Var2 = this.c;
            if (m40Var2 == m40.c) {
                return;
            }
            m40 m40Var3 = null;
            while (m40Var2 != null) {
                m40 m40Var4 = m40Var2.b;
                if (m40Var2.a != null) {
                    m40Var3 = m40Var2;
                } else if (m40Var3 != null) {
                    m40Var3.b = m40Var4;
                    if (m40Var3.a == null) {
                    }
                } else if (!f.c(this, m40Var2, m40Var4)) {
                }
                m40Var2 = m40Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        v85 v85Var;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                v85Var = new v85(z, new CancellationException("Future.cancel() was called."));
            } else {
                v85Var = z ? v85.b : v85.c;
            }
            if (f.e(this, obj, v85Var)) {
                if (z) {
                    b();
                }
                d(this);
                return true;
            }
        }
        return false;
    }

    public final void e(StringBuilder sb) {
        try {
            Object objA = nc5.a(this);
            sb.append("SUCCESS, result=[");
            sb.append(objA == this ? "this future" : String.valueOf(objA));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return a(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            m40 m40Var = this.c;
            if (m40Var != m40.c) {
                m40 m40Var2 = new m40();
                while (true) {
                    vy4 vy4Var = f;
                    vy4Var.a(m40Var2, m40Var);
                    if (vy4Var.c(this, m40Var, m40Var2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                c(m40Var2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return a(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(m40Var2);
                        break;
                    }
                    m40Var = this.c;
                    if (m40Var == m40.c) {
                    }
                }
            }
            return a(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return a(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        if (isDone()) {
            throw new TimeoutException("Waited " + j + Constants.SINGLE_SPACE + timeUnit.toString().toLowerCase(Locale.ROOT) + " but future completed as timeout expired");
        }
        throw new TimeoutException("Waited " + j + Constants.SINGLE_SPACE + timeUnit.toString().toLowerCase(Locale.ROOT) + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof v85;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final String toString() {
        String strF;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof v85) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                strF = f();
            } catch (RuntimeException e2) {
                strF = "Exception thrown from implementation: " + e2.getClass();
            }
            if (!wc1.a(strF)) {
                sb.append("PENDING, info=[");
                sb.append(strF);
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
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return a(obj2);
            }
            m40 m40Var = this.c;
            if (m40Var != m40.c) {
                m40 m40Var2 = new m40();
                do {
                    vy4 vy4Var = f;
                    vy4Var.a(m40Var2, m40Var);
                    if (vy4Var.c(this, m40Var, m40Var2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                c(m40Var2);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return a(obj);
                    }
                    m40Var = this.c;
                } while (m40Var != m40.c);
            }
            return a(this.a);
        }
        throw new InterruptedException();
    }
}
