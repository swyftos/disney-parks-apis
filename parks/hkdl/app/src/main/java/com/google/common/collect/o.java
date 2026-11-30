package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class o<F, T> extends i1<F> implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.h<F, ? extends T> a;
    final i1<T> b;

    o(com.google.common.base.h<F, ? extends T> hVar, i1<T> i1Var) {
        this.a = (com.google.common.base.h) com.google.common.base.p.s(hVar);
        this.b = (i1) com.google.common.base.p.s(i1Var);
    }

    @Override // com.google.common.collect.i1, java.util.Comparator
    public int compare(F f, F f2) {
        return this.b.compare(this.a.apply(f), this.a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.a.equals(oVar.a) && this.b.equals(oVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.l.b(this.a, this.b);
    }

    public String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
