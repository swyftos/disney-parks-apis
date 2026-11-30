package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class i1<T> implements Comparator<T> {
    protected i1() {
    }

    public static <T> i1<T> b(Comparator<T> comparator) {
        return comparator instanceof i1 ? (i1) comparator : new t(comparator);
    }

    public static <C extends Comparable> i1<C> d() {
        return c1.c;
    }

    public <U extends T> i1<U> a(Comparator<? super U> comparator) {
        return new v(this, (Comparator) com.google.common.base.p.s(comparator));
    }

    public <E extends T> j0<E> c(Iterable<E> iterable) {
        return j0.E(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    public <S extends T> i1<S> e() {
        return new e1(this);
    }

    public <S extends T> i1<S> f() {
        return new f1(this);
    }

    <T2 extends T> i1<Map.Entry<T2, ?>> g() {
        return (i1<Map.Entry<T2, ?>>) h(v0.l());
    }

    public <F> i1<F> h(com.google.common.base.h<F, ? extends T> hVar) {
        return new o(hVar, this);
    }

    public <S extends T> i1<S> i() {
        return new r1(this);
    }

    public <E extends T> List<E> j(Iterable<E> iterable) {
        Object[] objArrP = r0.p(iterable);
        Arrays.sort(objArrP, this);
        return u0.i(Arrays.asList(objArrP));
    }
}
