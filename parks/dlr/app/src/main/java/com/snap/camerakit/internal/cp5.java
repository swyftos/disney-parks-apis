package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cp5 implements b45 {
    public final Executor c;
    public final hj4 d;
    public ny3 e;
    public f94 f;
    public ll4 g;
    public ox1 h;
    public final w61 a = w61.a(cp5.class, null);
    public final Object b = new Object();
    public Collection i = new LinkedHashSet();
    public volatile ff5 j = new ff5();

    public cp5(Executor executor, hj4 hj4Var) {
        this.c = executor;
        this.d = hj4Var;
    }

    @Override // com.snap.camerakit.internal.b45
    public final Runnable a(au4 au4Var) {
        ox1 ox1Var = (ox1) au4Var;
        this.h = ox1Var;
        this.e = new ny3(ox1Var);
        this.f = new f94(ox1Var);
        this.g = new ll4(ox1Var);
        return null;
    }

    @Override // com.snap.camerakit.internal.b45
    public final void b(lg2 lg2Var) {
        throw null;
    }

    @Override // com.snap.camerakit.internal.oy4
    public final n63 c(rp3 rp3Var, jg1 jg1Var, v41 v41Var, d24[] d24VarArr) {
        ff5 ff5Var;
        oy4 oy4VarC;
        try {
            ab3 ab3Var = new ab3(rp3Var, jg1Var, v41Var, new om5(d24VarArr));
            ff5 ff5Var2 = this.j;
            while (true) {
                lg2 lg2Var = ff5Var2.b;
                if (lg2Var != null) {
                    d91 d91Var = new d91(lg2Var, ug3.PROCESSED, d24VarArr);
                    this.d.a();
                    return d91Var;
                }
                xi4 xi4Var = ff5Var2.a;
                if (xi4Var != null && (oy4VarC = hi2.c(xi4Var.a(ab3Var), Boolean.TRUE.equals(v41Var.g))) != null) {
                    n63 n63VarC = oy4VarC.c(ab3Var.c, ab3Var.b, ab3Var.a, d24VarArr);
                    this.d.a();
                    return n63VarC;
                }
                synchronized (this.b) {
                    ff5Var = this.j;
                    if (ff5Var2 == ff5Var) {
                        i55 i55VarE = e(ab3Var, d24VarArr);
                        this.d.a();
                        return i55VarE;
                    }
                }
                ff5Var2 = ff5Var;
            }
        } catch (Throwable th) {
            this.d.a();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.b45
    public final void d(lg2 lg2Var) {
        ll4 ll4Var;
        synchronized (this.b) {
            try {
                if (this.j.b != null) {
                    return;
                }
                this.j = new ff5(this.j.a, lg2Var);
                this.d.b.add((Runnable) gt0.a(new hv4(this, lg2Var), "runnable is null"));
                if (!g() && (ll4Var = this.g) != null) {
                    this.d.b.add((Runnable) gt0.a(ll4Var, "runnable is null"));
                    this.g = null;
                }
                this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final i55 e(ab3 ab3Var, d24[] d24VarArr) {
        int size;
        i55 i55Var = new i55(this, ab3Var, d24VarArr);
        this.i.add(i55Var);
        synchronized (this.b) {
            size = this.i.size();
        }
        if (size == 1) {
            this.d.b(this.e);
        }
        for (d24 d24Var : d24VarArr) {
            d24Var.getClass();
        }
        return i55Var;
    }

    public final void f(xi4 xi4Var) {
        ll4 ll4Var;
        synchronized (this.b) {
            this.j = new ff5(xi4Var, this.j.b);
            if (xi4Var != null && g()) {
                ArrayList<i55> arrayList = new ArrayList(this.i);
                ArrayList arrayList2 = new ArrayList();
                for (i55 i55Var : arrayList) {
                    wv3 wv3VarA = xi4Var.a(i55Var.k);
                    v41 v41Var = i55Var.k.a;
                    oy4 oy4VarC = hi2.c(wv3VarA, Boolean.TRUE.equals(v41Var.g));
                    if (oy4VarC != null) {
                        Executor executor = this.c;
                        Executor executor2 = v41Var.b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        x42 x42VarA = i55Var.l.a();
                        try {
                            ab3 ab3Var = i55Var.k;
                            n63 n63VarC = oy4VarC.c(ab3Var.c, ab3Var.b, ab3Var.a, i55Var.m);
                            i55Var.l.b(x42VarA);
                            wk0 wk0VarA = i55Var.a(n63VarC);
                            if (wk0VarA != null) {
                                executor.execute(wk0VarA);
                            }
                            arrayList2.add(i55Var);
                        } catch (Throwable th) {
                            i55Var.l.b(x42VarA);
                            throw th;
                        }
                    }
                }
                synchronized (this.b) {
                    try {
                        if (g()) {
                            this.i.removeAll(arrayList2);
                            if (this.i.isEmpty()) {
                                this.i = new LinkedHashSet();
                            }
                            if (!g()) {
                                this.d.b(this.f);
                                if (this.j.b != null && (ll4Var = this.g) != null) {
                                    this.d.b.add((Runnable) gt0.a(ll4Var, "runnable is null"));
                                    this.g = null;
                                }
                            }
                            this.d.a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean g() {
        boolean z;
        synchronized (this.b) {
            z = !this.i.isEmpty();
        }
        return z;
    }

    @Override // com.snap.camerakit.internal.dx0
    public final w61 a() {
        return this.a;
    }
}
