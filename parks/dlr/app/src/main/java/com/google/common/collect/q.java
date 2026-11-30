package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class q<F, T> extends d2<F> implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.k<F, ? extends T> a;
    final d2<T> b;

    q(com.google.common.base.k<F, ? extends T> kVar, d2<T> d2Var) {
        this.a = (com.google.common.base.k) com.google.common.base.s.s(kVar);
        this.b = (d2) com.google.common.base.s.s(d2Var);
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    public int compare(F f, F f2) {
        return this.b.compare(this.a.apply(f), this.a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.a.equals(qVar.a) && this.b.equals(qVar.b)) {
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
