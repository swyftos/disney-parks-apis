package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class c1 extends i1<Comparable<?>> implements Serializable {
    static final c1 c = new c1();
    private static final long serialVersionUID = 0;
    private transient i1<Comparable<?>> a;
    private transient i1<Comparable<?>> b;

    private c1() {
    }

    private Object readResolve() {
        return c;
    }

    @Override // com.google.common.collect.i1
    public <S extends Comparable<?>> i1<S> e() {
        i1<S> i1Var = (i1<S>) this.a;
        if (i1Var != null) {
            return i1Var;
        }
        i1<S> i1VarE = super.e();
        this.a = i1VarE;
        return i1VarE;
    }

    @Override // com.google.common.collect.i1
    public <S extends Comparable<?>> i1<S> f() {
        i1<S> i1Var = (i1<S>) this.b;
        if (i1Var != null) {
            return i1Var;
        }
        i1<S> i1VarF = super.f();
        this.b = i1VarF;
        return i1VarF;
    }

    @Override // com.google.common.collect.i1
    public <S extends Comparable<?>> i1<S> i() {
        return q1.a;
    }

    @Override // com.google.common.collect.i1, java.util.Comparator
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.p.s(comparable);
        com.google.common.base.p.s(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
