package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dd1 {
    public final m72 a;
    public final String b;
    public boolean c;
    public wi0 d;
    public final ArrayList e;
    public boolean f;

    public dd1(m72 m72Var, String str) {
        vc0.j(m72Var, "taskRunner");
        vc0.j(str, "name");
        this.a = m72Var;
        this.b = str;
        this.e = new ArrayList();
    }

    public final void a() {
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.a) {
            if (d()) {
                this.a.c(this);
            }
        }
    }

    public final void b(wi0 wi0Var, long j) {
        vc0.j(wi0Var, "task");
        synchronized (this.a) {
            if (!this.c) {
                if (c(wi0Var, j, false)) {
                    this.a.c(this);
                }
            } else if (wi0Var.b) {
                if (m72.i.isLoggable(Level.FINE)) {
                    ht0.b(wi0Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (m72.i.isLoggable(Level.FINE)) {
                    ht0.b(wi0Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean c(wi0 wi0Var, long j, boolean z) {
        vc0.j(wi0Var, "task");
        dd1 dd1Var = wi0Var.c;
        if (dd1Var != this) {
            if (dd1Var != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            wi0Var.c = this;
        }
        jn1 jn1Var = this.a.a;
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        int iIndexOf = this.e.indexOf(wi0Var);
        if (iIndexOf != -1) {
            if (wi0Var.d <= j2) {
                if (m72.i.isLoggable(Level.FINE)) {
                    ht0.b(wi0Var, this, "already scheduled");
                }
                return false;
            }
            this.e.remove(iIndexOf);
        }
        wi0Var.d = j2;
        if (m72.i.isLoggable(Level.FINE)) {
            ht0.b(wi0Var, this, z ? "run again after ".concat(ht0.a(j2 - jNanoTime)) : "scheduled after ".concat(ht0.a(j2 - jNanoTime)));
        }
        Iterator it = this.e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((wi0) it.next()).d - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.e.size();
        }
        this.e.add(size, wi0Var);
        return size == 0;
    }

    public final boolean d() {
        wi0 wi0Var = this.d;
        if (wi0Var != null && wi0Var.b) {
            this.f = true;
        }
        boolean z = false;
        for (int size = this.e.size() - 1; -1 < size; size--) {
            if (((wi0) this.e.get(size)).b) {
                wi0 wi0Var2 = (wi0) this.e.get(size);
                if (m72.i.isLoggable(Level.FINE)) {
                    ht0.b(wi0Var2, this, "canceled");
                }
                this.e.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void e() {
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.a) {
            this.c = true;
            if (d()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
