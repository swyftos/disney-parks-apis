package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m72 {
    public static final m72 h = new m72(new jn1(bf3.n(bf3.g + " TaskRunner", true)));
    public static final Logger i;
    public final jn1 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ix1 g = new ix1(this);

    static {
        Logger logger = Logger.getLogger(m72.class.getName());
        vc0.i(logger, "getLogger(TaskRunner::class.java.name)");
        i = logger;
    }

    public m72(jn1 jn1Var) {
        this.a = jn1Var;
    }

    public static final void d(m72 m72Var, wi0 wi0Var) {
        m72Var.getClass();
        if (bf3.f && Thread.holdsLock(m72Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + m72Var);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(wi0Var.a);
        try {
            long jA = wi0Var.a();
            synchronized (m72Var) {
                m72Var.b(wi0Var, jA);
            }
        } finally {
            synchronized (m72Var) {
                m72Var.b(wi0Var, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final wi0 a() {
        wi0 wi0Var;
        long j;
        boolean z;
        if (bf3.f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (true) {
            wi0 wi0Var2 = null;
            if (this.f.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = this.f.iterator();
            long jMin = LongCompanionObject.MAX_VALUE;
            wi0 wi0Var3 = null;
            while (true) {
                if (!it.hasNext()) {
                    wi0Var = wi0Var2;
                    j = jNanoTime;
                    z = false;
                    break;
                }
                wi0 wi0Var4 = (wi0) ((dd1) it.next()).e.get(0);
                wi0Var = wi0Var2;
                j = jNanoTime;
                long jMax = Math.max(0L, wi0Var4.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (wi0Var3 != null) {
                        z = true;
                        break;
                    }
                    wi0Var3 = wi0Var4;
                }
                wi0Var2 = wi0Var;
                jNanoTime = j;
            }
            if (wi0Var3 != null) {
                if (bf3.f && !Thread.holdsLock(this)) {
                    throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
                }
                wi0Var3.d = -1L;
                dd1 dd1Var = wi0Var3.c;
                vc0.d(dd1Var);
                dd1Var.e.remove(wi0Var3);
                this.f.remove(dd1Var);
                dd1Var.d = wi0Var3;
                this.e.add(dd1Var);
                if (z || (!this.c && !this.f.isEmpty())) {
                    jn1 jn1Var = this.a;
                    ix1 ix1Var = this.g;
                    vc0.j(ix1Var, "runnable");
                    jn1Var.a.execute(ix1Var);
                }
                return wi0Var3;
            }
            if (this.c) {
                if (jMin < this.d - j) {
                    notify();
                }
                return wi0Var;
            }
            this.c = true;
            this.d = j + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                } catch (InterruptedException unused) {
                    e();
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void b(wi0 wi0Var, long j) {
        if (bf3.f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        dd1 dd1Var = wi0Var.c;
        vc0.d(dd1Var);
        if (dd1Var.d != wi0Var) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z = dd1Var.f;
        dd1Var.f = false;
        dd1Var.d = null;
        this.e.remove(dd1Var);
        if (j != -1 && !z && !dd1Var.c) {
            dd1Var.c(wi0Var, j, true);
        }
        if (dd1Var.e.isEmpty()) {
            return;
        }
        this.f.add(dd1Var);
    }

    public final void c(dd1 dd1Var) {
        vc0.j(dd1Var, "taskQueue");
        if (bf3.f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (dd1Var.d == null) {
            if (dd1Var.e.isEmpty()) {
                this.f.remove(dd1Var);
            } else {
                ArrayList arrayList = this.f;
                vc0.j(arrayList, "<this>");
                if (!arrayList.contains(dd1Var)) {
                    arrayList.add(dd1Var);
                }
            }
        }
        if (this.c) {
            notify();
            return;
        }
        jn1 jn1Var = this.a;
        ix1 ix1Var = this.g;
        vc0.j(ix1Var, "runnable");
        jn1Var.a.execute(ix1Var);
    }

    public final void e() {
        int size = this.e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((dd1) this.e.get(size)).d();
            }
        }
        for (int size2 = this.f.size() - 1; -1 < size2; size2--) {
            dd1 dd1Var = (dd1) this.f.get(size2);
            dd1Var.d();
            if (dd1Var.e.isEmpty()) {
                this.f.remove(size2);
            }
        }
    }

    public final dd1 f() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new dd1(this, ue5.a(i2, "Q"));
    }
}
