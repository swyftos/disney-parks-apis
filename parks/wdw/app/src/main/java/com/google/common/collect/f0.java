package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes34.dex */
final class f0<T> extends g2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final a1<T, Integer> a;

    f0(List<T> list) {
        this(t1.o(list));
    }

    private int a(T t) {
        Integer num = this.a.get(t);
        if (num != null) {
            return num.intValue();
        }
        throw new g2.c(t);
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    public int compare(T t, T t2) {
        return a(t) - a(t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof f0) {
            return this.a.equals(((f0) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.a.keySet() + ")";
    }

    f0(a1<T, Integer> a1Var) {
        this.a = a1Var;
    }
}
