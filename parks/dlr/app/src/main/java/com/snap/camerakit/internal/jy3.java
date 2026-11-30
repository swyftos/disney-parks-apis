package com.snap.camerakit.internal;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jy3 {
    public final long a;
    public final dd1 b;
    public final eo3 c;
    public final ConcurrentLinkedQueue d;

    public jy3(m72 m72Var, TimeUnit timeUnit) {
        vc0.j(m72Var, "taskRunner");
        this.a = timeUnit.toNanos(5L);
        this.b = m72Var.f();
        this.c = new eo3(this, ej1.a(new StringBuilder(), bf3.g, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    public final int a(gd3 gd3Var, long j) {
        if (bf3.f && !Thread.holdsLock(gd3Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + gd3Var);
        }
        ArrayList arrayList = gd3Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + gd3Var.b.a.h + " was leaked. Did you forget to close a response body?";
                u21 u21Var = u21.a;
                u21.a.c(((zo1) reference).a, str);
                arrayList.remove(i);
                gd3Var.j = true;
                if (arrayList.isEmpty()) {
                    gd3Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public final void b(gd3 gd3Var) {
        if (!bf3.f || Thread.holdsLock(gd3Var)) {
            this.d.add(gd3Var);
            this.b.b(this.c, 0L);
        } else {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + gd3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0032 A[SYNTHETIC] */
    public final boolean c(wx2 wx2Var, z82 z82Var, List list, boolean z) {
        vc0.j(z82Var, "call");
        for (gd3 gd3Var : this.d) {
            vc0.i(gd3Var, "connection");
            synchronized (gd3Var) {
                if (z) {
                    try {
                        if (gd3Var.g == null) {
                            continue;
                        } else if (gd3Var.j(wx2Var, list)) {
                            z82Var.e(gd3Var);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (gd3Var.j(wx2Var, list)) {
                    z82Var.e(gd3Var);
                    return true;
                }
            }
        }
        return false;
    }
}
