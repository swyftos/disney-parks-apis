package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class d0<T> extends d2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final x0<T, Integer> a;

    d0(List<T> list) {
        this(q1.o(list));
    }

    private int a(T t) {
        Integer num = this.a.get(t);
        if (num != null) {
            return num.intValue();
        }
        throw new d2.c(t);
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    public int compare(T t, T t2) {
        return a(t) - a(t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof d0) {
            return this.a.equals(((d0) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.a.keySet() + ")";
    }

    d0(x0<T, Integer> x0Var) {
        this.a = x0Var;
    }
}
