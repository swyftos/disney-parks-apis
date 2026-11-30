package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sw5 implements Iterator {
    public m66 a;
    public m66 b = null;
    public int c;
    public final /* synthetic */ d3 d;

    public sw5(d3 d3Var) {
        this.d = d3Var;
        this.a = d3Var.e.d;
        this.c = d3Var.d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != this.d.e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        m66 m66Var = this.b;
        if (m66Var == null) {
            throw new IllegalStateException();
        }
        this.d.j(m66Var, true);
        this.b = null;
        this.c = this.d.d;
    }
}
