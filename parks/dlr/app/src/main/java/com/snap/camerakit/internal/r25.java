package com.snap.camerakit.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r25 extends AbstractSet {
    public final /* synthetic */ d3 a;

    public r25(d3 d3Var) {
        this.a = d3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        Object value;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        d3 d3Var = this.a;
        Map.Entry entry = (Map.Entry) obj;
        d3Var.getClass();
        m66 m66VarB = d3Var.b(entry.getKey());
        if (m66VarB == null || ((obj2 = m66VarB.g) != (value = entry.getValue()) && (obj2 == null || !obj2.equals(value)))) {
            m66VarB = null;
        }
        return m66VarB != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new os4(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object obj2;
        Object value;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        d3 d3Var = this.a;
        Map.Entry entry = (Map.Entry) obj;
        d3Var.getClass();
        m66 m66VarB = d3Var.b(entry.getKey());
        if (m66VarB == null || ((obj2 = m66VarB.g) != (value = entry.getValue()) && (obj2 == null || !obj2.equals(value)))) {
            m66VarB = null;
        }
        if (m66VarB == null) {
            return false;
        }
        this.a.j(m66VarB, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.c;
    }
}
