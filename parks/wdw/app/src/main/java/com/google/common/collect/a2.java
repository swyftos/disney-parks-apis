package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
final class a2 extends g2<Comparable<?>> implements Serializable {
    static final a2 c = new a2();
    private static final long serialVersionUID = 0;
    private transient g2<Comparable<?>> a;
    private transient g2<Comparable<?>> b;

    private a2() {
    }

    private Object readResolve() {
        return c;
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.s.s(comparable);
        com.google.common.base.s.s(comparable2);
        return comparable.compareTo(comparable2);
    }

    @Override // com.google.common.collect.g2
    public <S extends Comparable<?>> g2<S> nullsFirst() {
        g2<S> g2Var = (g2<S>) this.a;
        if (g2Var != null) {
            return g2Var;
        }
        g2<S> g2VarNullsFirst = super.nullsFirst();
        this.a = g2VarNullsFirst;
        return g2VarNullsFirst;
    }

    @Override // com.google.common.collect.g2
    public <S extends Comparable<?>> g2<S> nullsLast() {
        g2<S> g2Var = (g2<S>) this.b;
        if (g2Var != null) {
            return g2Var;
        }
        g2<S> g2VarNullsLast = super.nullsLast();
        this.b = g2VarNullsLast;
        return g2VarNullsLast;
    }

    @Override // com.google.common.collect.g2
    public <S extends Comparable<?>> g2<S> reverse() {
        return r2.a;
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
