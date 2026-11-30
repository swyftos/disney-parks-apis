package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class t<T> extends i1<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<T> a;

    t(Comparator<T> comparator) {
        this.a = (Comparator) com.google.common.base.p.s(comparator);
    }

    @Override // com.google.common.collect.i1, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            return this.a.equals(((t) obj).a);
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
