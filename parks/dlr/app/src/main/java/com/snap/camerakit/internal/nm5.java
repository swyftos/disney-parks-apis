package com.snap.camerakit.internal;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nm5 extends AbstractSet {
    public final /* synthetic */ d3 a;

    public nm5(d3 d3Var) {
        this.a = d3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new oc5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        d3 d3Var = this.a;
        m66 m66VarB = d3Var.b(obj);
        if (m66VarB != null) {
            d3Var.j(m66VarB, true);
        }
        return m66VarB != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.c;
    }
}
