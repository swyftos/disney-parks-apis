package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class r1<T> extends i1<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final i1<? super T> a;

    r1(i1<? super T> i1Var) {
        this.a = (i1) com.google.common.base.p.s(i1Var);
    }

    @Override // com.google.common.collect.i1, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r1) {
            return this.a.equals(((r1) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return -this.a.hashCode();
    }

    @Override // com.google.common.collect.i1
    public <S extends T> i1<S> i() {
        return this.a;
    }

    public String toString() {
        return this.a + ".reverse()";
    }
}
