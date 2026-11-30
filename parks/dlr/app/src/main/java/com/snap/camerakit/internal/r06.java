package com.snap.camerakit.internal;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r06 {
    public ThreadPoolExecutor a;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.a == null) {
                this.a = new ThreadPoolExecutor(0, IntCompanionObject.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), bf3.n(bf3.g + " Dispatcher", false));
            }
            threadPoolExecutor = this.a;
            vc0.d(threadPoolExecutor);
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public final void b(te1 te1Var) {
        te1 te1Var2;
        synchronized (this) {
            try {
                this.b.add(te1Var);
                z82 z82Var = te1Var.c;
                if (!z82Var.c) {
                    String str = z82Var.b.a.d;
                    Iterator it = this.c.iterator();
                    do {
                        if (!it.hasNext()) {
                            Iterator it2 = this.b.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    te1Var2 = null;
                                    break;
                                }
                                te1Var2 = (te1) it2.next();
                            } while (!vc0.f(te1Var2.c.b.a.d, str));
                        } else {
                            te1Var2 = (te1) it.next();
                        }
                    } while (!vc0.f(te1Var2.c.b.a.d, str));
                    if (te1Var2 != null) {
                        te1Var.b = te1Var2.b;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e();
    }

    public final synchronized void c(z82 z82Var) {
        this.d.add(z82Var);
    }

    public final void d(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        e();
    }

    public final void e() {
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.b.iterator();
                vc0.i(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    te1 te1Var = (te1) it.next();
                    if (this.c.size() >= 64) {
                        break;
                    }
                    if (te1Var.b.get() < 5) {
                        it.remove();
                        te1Var.b.incrementAndGet();
                        arrayList.add(te1Var);
                        this.c.add(te1Var);
                    }
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            te1 te1Var2 = (te1) arrayList.get(i);
            ExecutorService executorServiceA = a();
            te1Var2.getClass();
            r06 r06Var = te1Var2.c.a.a;
            if (bf3.f && Thread.holdsLock(r06Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r06Var);
            }
            try {
                try {
                    ((ThreadPoolExecutor) executorServiceA).execute(te1Var2);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    te1Var2.c.h(interruptedIOException);
                    te1Var2.a.b(te1Var2.c, interruptedIOException);
                    r06 r06Var2 = te1Var2.c.a.a;
                    r06Var2.getClass();
                    te1Var2.b.decrementAndGet();
                    r06Var2.d(r06Var2.c, te1Var2);
                }
            } catch (Throwable th2) {
                r06 r06Var3 = te1Var2.c.a.a;
                r06Var3.getClass();
                te1Var2.b.decrementAndGet();
                r06Var3.d(r06Var3.c, te1Var2);
                throw th2;
            }
        }
    }

    public final void f(te1 te1Var) {
        vc0.j(te1Var, "call");
        te1Var.b.decrementAndGet();
        d(this.c, te1Var);
    }

    public final void g(z82 z82Var) {
        d(this.d, z82Var);
    }

    public final synchronized int h() {
        return this.d.size() + this.c.size();
    }
}
