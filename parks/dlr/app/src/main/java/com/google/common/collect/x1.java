package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class x1 extends d2<Comparable<?>> implements Serializable {
    static final x1 c = new x1();
    private static final long serialVersionUID = 0;
    private transient d2<Comparable<?>> a;
    private transient d2<Comparable<?>> b;

    private x1() {
    }

    private Object readResolve() {
        return c;
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.s.s(comparable);
        com.google.common.base.s.s(comparable2);
        return comparable.compareTo(comparable2);
    }

    @Override // com.google.common.collect.d2
    public <S extends Comparable<?>> d2<S> nullsFirst() {
        d2<S> d2Var = (d2<S>) this.a;
        if (d2Var != null) {
            return d2Var;
        }
        d2<S> d2VarNullsFirst = super.nullsFirst();
        this.a = d2VarNullsFirst;
        return d2VarNullsFirst;
    }

    @Override // com.google.common.collect.d2
    public <S extends Comparable<?>> d2<S> nullsLast() {
        d2<S> d2Var = (d2<S>) this.b;
        if (d2Var != null) {
            return d2Var;
        }
        d2<S> d2VarNullsLast = super.nullsLast();
        this.b = d2VarNullsLast;
        return d2VarNullsLast;
    }

    @Override // com.google.common.collect.d2
    public <S extends Comparable<?>> d2<S> reverse() {
        return o2.a;
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
