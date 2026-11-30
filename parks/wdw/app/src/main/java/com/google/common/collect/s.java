package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
final class s<F, T> extends g2<F> implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.k<F, ? extends T> a;
    final g2<T> b;

    s(com.google.common.base.k<F, ? extends T> kVar, g2<T> g2Var) {
        this.a = (com.google.common.base.k) com.google.common.base.s.s(kVar);
        this.b = (g2) com.google.common.base.s.s(g2Var);
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    public int compare(F f, F f2) {
        return this.b.compare(this.a.apply(f), this.a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.a.equals(sVar.a) && this.b.equals(sVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.o.b(this.a, this.b);
    }

    public String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
