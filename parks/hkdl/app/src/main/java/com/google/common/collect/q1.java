package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class q1 extends i1<Comparable<?>> implements Serializable {
    static final q1 a = new q1();
    private static final long serialVersionUID = 0;

    private q1() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.i1
    public <S extends Comparable<?>> i1<S> i() {
        return i1.d();
    }

    @Override // com.google.common.collect.i1, java.util.Comparator
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.p.s(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
