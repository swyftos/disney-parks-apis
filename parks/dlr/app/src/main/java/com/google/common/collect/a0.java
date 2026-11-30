package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class a0<T> extends d2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<? super T>[] a;

    a0(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.a = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    public int compare(T t, T t2) {
        int i = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            return Arrays.equals(this.a, ((a0) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.a) + ")";
    }

    a0(Iterable<? extends Comparator<? super T>> iterable) {
        this.a = (Comparator[]) h1.r(iterable, new Comparator[0]);
    }
}
