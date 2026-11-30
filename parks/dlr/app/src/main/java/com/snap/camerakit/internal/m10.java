package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m10 {
    public final int a;
    public final i6 b;
    public final CopyOnWriteArrayList c;

    public m10() {
        this.c = new CopyOnWriteArrayList();
        this.a = 0;
        this.b = null;
    }

    public final long a(long j) {
        long jT = up3.t(j);
        if (jT == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jT;
    }

    public final /* synthetic */ void b(nb0 nb0Var, k55 k55Var) {
        nb0Var.E(this.a, this.b, k55Var);
    }

    public final /* synthetic */ void c(nb0 nb0Var, t66 t66Var, k55 k55Var) {
        nb0Var.o(this.a, this.b, t66Var, k55Var);
    }

    public final /* synthetic */ void d(nb0 nb0Var, t66 t66Var, k55 k55Var, IOException iOException, boolean z) {
        nb0Var.y(this.a, this.b, t66Var, k55Var, iOException, z);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.snap.camerakit.internal.nb0, java.lang.Object] */
    public final void e(final k55 k55Var) {
        for (zq zqVar : this.c) {
            final ?? r2 = zqVar.b;
            up3.n(zqVar.a, new Runnable() { // from class: com.snap.camerakit.internal.k10
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(r2, k55Var);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.snap.camerakit.internal.nb0, java.lang.Object] */
    public final void f(final t66 t66Var, final k55 k55Var) {
        for (zq zqVar : this.c) {
            final ?? r2 = zqVar.b;
            up3.n(zqVar.a, new Runnable() { // from class: com.snap.camerakit.internal.j10
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(r2, t66Var, k55Var);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.snap.camerakit.internal.nb0, java.lang.Object] */
    public final void g(final t66 t66Var, final k55 k55Var, final IOException iOException, final boolean z) {
        for (zq zqVar : this.c) {
            final ?? r4 = zqVar.b;
            up3.n(zqVar.a, new Runnable() { // from class: com.snap.camerakit.internal.l10
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(r4, t66Var, k55Var, iOException, z);
                }
            });
        }
    }

    public final /* synthetic */ void h(nb0 nb0Var, t66 t66Var, k55 k55Var) {
        nb0Var.q(this.a, this.b, t66Var, k55Var);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.snap.camerakit.internal.nb0, java.lang.Object] */
    public final void i(final t66 t66Var, final k55 k55Var) {
        for (zq zqVar : this.c) {
            final ?? r2 = zqVar.b;
            up3.n(zqVar.a, new Runnable() { // from class: com.snap.camerakit.internal.h10
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h(r2, t66Var, k55Var);
                }
            });
        }
    }

    public final /* synthetic */ void j(nb0 nb0Var, t66 t66Var, k55 k55Var) {
        nb0Var.p(this.a, this.b, t66Var, k55Var);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.snap.camerakit.internal.nb0, java.lang.Object] */
    public final void k(final t66 t66Var, final k55 k55Var) {
        for (zq zqVar : this.c) {
            final ?? r2 = zqVar.b;
            up3.n(zqVar.a, new Runnable() { // from class: com.snap.camerakit.internal.i10
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.j(r2, t66Var, k55Var);
                }
            });
        }
    }

    public m10(CopyOnWriteArrayList copyOnWriteArrayList, int i, i6 i6Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = i6Var;
    }
}
