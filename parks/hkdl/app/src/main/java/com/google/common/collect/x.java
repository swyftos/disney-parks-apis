package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class x<E> implements Iterable<E> {
    private final com.google.common.base.m<Iterable<E>> a;

    class a extends x<E> {
        final /* synthetic */ Iterable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.b = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.b.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends x<T> {
        final /* synthetic */ Iterable[] b;

        class a extends com.google.common.collect.a<Iterator<? extends T>> {
            a(int i) {
                super(i);
            }

            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> a(int i) {
                return b.this.b[i].iterator();
            }
        }

        b(Iterable[] iterableArr) {
            this.b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return s0.e(new a(this.b.length));
        }
    }

    protected x() {
        this.a = com.google.common.base.m.a();
    }

    public static <T> x<T> f(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return g(iterable, iterable2);
    }

    private static <T> x<T> g(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            com.google.common.base.p.s(iterable);
        }
        return new b(iterableArr);
    }

    public static <E> x<E> m(Iterable<E> iterable) {
        return iterable instanceof x ? (x) iterable : new a(iterable, iterable);
    }

    private Iterable<E> n() {
        return this.a.f(this);
    }

    public final boolean a(com.google.common.base.q<? super E> qVar) {
        return r0.b(n(), qVar);
    }

    public final boolean c(com.google.common.base.q<? super E> qVar) {
        return r0.c(n(), qVar);
    }

    public final x<E> d(Iterable<? extends E> iterable) {
        return f(n(), iterable);
    }

    public final x<E> e(E... eArr) {
        return f(n(), Arrays.asList(eArr));
    }

    public final <C extends Collection<? super E>> C h(C c) {
        com.google.common.base.p.s(c);
        Iterable<E> iterableN = n();
        if (iterableN instanceof Collection) {
            c.addAll((Collection) iterableN);
            return c;
        }
        Iterator<E> it = iterableN.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public final x<E> i(com.google.common.base.q<? super E> qVar) {
        return m(r0.e(n(), qVar));
    }

    public final com.google.common.base.m<E> j(com.google.common.base.q<? super E> qVar) {
        return r0.s(n(), qVar);
    }

    public final j0<E> o() {
        return j0.p(n());
    }

    public final p0<E> p() {
        return p0.p(n());
    }

    public final j0<E> q(Comparator<? super E> comparator) {
        return i1.b(comparator).c(n());
    }

    public final <T> x<T> r(com.google.common.base.h<? super E, T> hVar) {
        return m(r0.r(n(), hVar));
    }

    public final int size() {
        return r0.n(n());
    }

    public final <K> l0<K, E> t(com.google.common.base.h<? super E, K> hVar) {
        return v0.A(n(), hVar);
    }

    public String toString() {
        return r0.q(n());
    }

    x(Iterable<E> iterable) {
        this.a = com.google.common.base.m.e(iterable);
    }
}
