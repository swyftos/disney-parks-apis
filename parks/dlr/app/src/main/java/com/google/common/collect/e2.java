package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class e2 {
    static <T> T[] a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    static <T> T[] b(T[] tArr, int i) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i);
    }

    static <K, V> Map<K, V> c(int i) {
        return t.A(i);
    }

    static <E> Set<E> d(int i) {
        return u.j(i);
    }

    static <K, V> Map<K, V> e(int i) {
        return w.i0(i);
    }

    static <E> Set<E> f(int i) {
        return x.H(i);
    }

    static <K, V> Map<K, V> g() {
        return t.v();
    }

    static o1 h(o1 o1Var) {
        return o1Var.l();
    }
}
