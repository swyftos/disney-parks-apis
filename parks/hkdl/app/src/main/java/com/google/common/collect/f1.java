package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class f1<T> extends i1<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final i1<? super T> a;

    f1(i1<? super T> i1Var) {
        this.a = i1Var;
    }

    @Override // com.google.common.collect.i1, java.util.Comparator
    public int compare(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return 1;
        }
        if (t2 == null) {
            return -1;
        }
        return this.a.compare(t, t2);
    }

    @Override // com.google.common.collect.i1
    public <S extends T> i1<S> e() {
        return this.a.e();
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f1) {
            return this.a.equals(((f1) obj).a);
        }
        return false;
    }

    @Override // com.google.common.collect.i1
    public <S extends T> i1<S> f() {
        return this;
    }

    public int hashCode() {
        return this.a.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.i1
    public <S extends T> i1<S> i() {
        return this.a.i().e();
    }

    public String toString() {
        return this.a + ".nullsLast()";
    }
}
