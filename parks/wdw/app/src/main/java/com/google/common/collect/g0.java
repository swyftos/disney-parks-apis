package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes34.dex */
public abstract class g0<E> implements Iterable<E> {
    private final com.google.common.base.p<Iterable<E>> a;

    class a extends g0<E> {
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
    class b<T> extends g0<T> {
        final /* synthetic */ Iterable b;

        b(Iterable iterable) {
            this.b = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return l1.e(l1.A(this.b.iterator(), new com.google.common.base.k() { // from class: com.google.common.collect.h0
                @Override // com.google.common.base.k
                public final Object apply(Object obj) {
                    return ((Iterable) obj).iterator();
                }
            }));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> extends g0<T> {
        final /* synthetic */ Iterable[] b;

        class a extends com.google.common.collect.a<Iterator<? extends T>> {
            a(int i) {
                super(i);
            }

            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> a(int i) {
                return c.this.b[i].iterator();
            }
        }

        c(Iterable[] iterableArr) {
            this.b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return l1.e(new a(this.b.length));
        }
    }

    protected g0() {
        this.a = com.google.common.base.p.a();
    }

    public static <T> g0<T> g(Iterable<? extends Iterable<? extends T>> iterable) {
        com.google.common.base.s.s(iterable);
        return new b(iterable);
    }

    public static <T> g0<T> h(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return i(iterable, iterable2);
    }

    private static <T> g0<T> i(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            com.google.common.base.s.s(iterable);
        }
        return new c(iterableArr);
    }

    public static <E> g0<E> q(Iterable<E> iterable) {
        return iterable instanceof g0 ? (g0) iterable : new a(iterable, iterable);
    }

    private Iterable<E> r() {
        return this.a.g(this);
    }

    public final <K> a1<K, E> A(com.google.common.base.k<? super E, K> kVar) {
        return t1.K(r(), kVar);
    }

    public final boolean a(com.google.common.base.t<? super E> tVar) {
        return k1.b(r(), tVar);
    }

    public final boolean d(com.google.common.base.t<? super E> tVar) {
        return k1.c(r(), tVar);
    }

    public final g0<E> e(Iterable<? extends E> iterable) {
        return h(r(), iterable);
    }

    public final g0<E> f(E... eArr) {
        return h(r(), Arrays.asList(eArr));
    }

    public final boolean isEmpty() {
        return !r().iterator().hasNext();
    }

    public final <C extends Collection<? super E>> C j(C c2) {
        com.google.common.base.s.s(c2);
        Iterable<E> iterableR = r();
        if (iterableR instanceof Collection) {
            c2.addAll((Collection) iterableR);
            return c2;
        }
        Iterator<E> it = iterableR.iterator();
        while (it.hasNext()) {
            c2.add(it.next());
        }
        return c2;
    }

    public final g0<E> k(com.google.common.base.t<? super E> tVar) {
        return q(k1.e(r(), tVar));
    }

    public final <T> g0<T> l(Class<T> cls) {
        return q(k1.f(r(), cls));
    }

    public final com.google.common.base.p<E> o() {
        Iterator<E> it = r().iterator();
        return it.hasNext() ? com.google.common.base.p.e(it.next()) : com.google.common.base.p.a();
    }

    public final com.google.common.base.p<E> p(com.google.common.base.t<? super E> tVar) {
        return k1.u(r(), tVar);
    }

    public final <K> z0<K, E> s(com.google.common.base.k<? super E, K> kVar) {
        return w1.b(r(), kVar);
    }

    public final int size() {
        return k1.o(r());
    }

    public final String t(com.google.common.base.l lVar) {
        return lVar.f(this);
    }

    public String toString() {
        return k1.s(r());
    }

    public final y0<E> u() {
        return y0.r(r());
    }

    public final f1<E> v() {
        return f1.k(r());
    }

    public final h1<E> w() {
        return h1.s(r());
    }

    public final y0<E> x(Comparator<? super E> comparator) {
        return g2.from(comparator).immutableSortedCopy(r());
    }

    public final <T> g0<T> y(com.google.common.base.k<? super E, T> kVar) {
        return q(k1.t(r(), kVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> g0<T> z(com.google.common.base.k<? super E, ? extends Iterable<? extends T>> kVar) {
        return g(y(kVar));
    }

    g0(Iterable<E> iterable) {
        this.a = com.google.common.base.p.e(iterable);
    }
}
