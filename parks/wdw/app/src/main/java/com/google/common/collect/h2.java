package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
final class h2 {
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
        return v.z(i);
    }

    static <E> Set<E> d(int i) {
        return w.j(i);
    }

    static <K, V> Map<K, V> e(int i) {
        return y.d0(i);
    }

    static <E> Set<E> f(int i) {
        return z.G(i);
    }

    static <K, V> Map<K, V> g() {
        return v.u();
    }

    static r1 h(r1 r1Var) {
        return r1Var.l();
    }
}
