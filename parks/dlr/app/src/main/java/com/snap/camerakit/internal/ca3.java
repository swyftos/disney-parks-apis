package com.snap.camerakit.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ca3 implements Closeable {
    public final wp2 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final e03 e;
    public final yd1 f;
    public final yd1 g;
    public final yd1 h;

    public ca3(wh0 wh0Var) {
        wp2 wp2Var = new wp2(wh0Var);
        this.a = wp2Var;
        z02 z02Var = new z02(new cc6(wp2Var));
        this.b = z02Var;
        z02 z02Var2 = new z02(new d40(z02Var));
        this.c = z02Var2;
        z02 z02Var3 = new z02(e.a);
        this.d = z02Var3;
        e03 e03Var = new e03(wh0Var);
        this.e = e03Var;
        z02 z02Var4 = new z02(new mt(wp2Var, z02Var, z02Var2, z02Var3, e03Var));
        this.f = z02Var4;
        this.g = new z02(new zi(z02Var2));
        this.h = new z02(new lo0(new z02(new ae0(z02Var4, e03Var))));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r90 r90Var = fu0.a;
        r90Var.a("NetworkStatusComponent", "close", new Object[0]);
        ((nj1) this.d.get()).c();
        r90Var.a("NetworkStatusComponent", "closed", new Object[0]);
    }
}
