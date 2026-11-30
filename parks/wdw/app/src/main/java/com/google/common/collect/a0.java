package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes34.dex */
final class a0<T> extends g2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<T> a;

    a0(Comparator<T> comparator) {
        this.a = (Comparator) com.google.common.base.s.s(comparator);
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            return this.a.equals(((a0) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
