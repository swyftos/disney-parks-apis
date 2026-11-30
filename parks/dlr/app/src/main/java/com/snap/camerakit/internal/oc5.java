package com.snap.camerakit.internal;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oc5 extends sw5 {
    public oc5(nm5 nm5Var) {
        super(nm5Var.a);
    }

    @Override // java.util.Iterator
    public final Object next() {
        m66 m66Var = this.a;
        d3 d3Var = this.d;
        if (m66Var == d3Var.e) {
            throw new NoSuchElementException();
        }
        if (d3Var.d != this.c) {
            throw new ConcurrentModificationException();
        }
        this.a = m66Var.d;
        this.b = m66Var;
        return m66Var.f;
    }
}
