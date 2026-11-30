package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class e0<E> implements Iterable<E> {
    private final com.google.common.base.p<Iterable<E>> a;

    class a extends e0<E> {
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
    class b<T> extends e0<T> {
        final /* synthetic */ Iterable b;

        b(Iterable iterable) {
            this.b = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return i1.e(i1.A(this.b.iterator(), new com.google.common.base.k() { // from class: com.google.common.collect.f0
                @Override // com.google.common.base.k
                public final Object apply(Object obj) {
                    return ((Iterable) obj).iterator();
                }
            }));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> extends e0<T> {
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
            return i1.e(new a(this.b.length));
        }
    }

    protected e0() {
        this.a = com.google.common.base.p.a();
    }

    public static <T> e0<T> g(Iterable<? extends Iterable<? extends T>> iterable) {
        com.google.common.base.s.s(iterable);
        return new b(iterable);
    }

    public static <T> e0<T> h(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return i(iterable, iterable2);
    }

    private static <T> e0<T> i(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            com.google.common.base.s.s(iterable);
        }
        return new c(iterableArr);
    }

    public static <E> e0<E> p(Iterable<E> iterable) {
        return iterable instanceof e0 ? (e0) iterable : new a(iterable, iterable);
    }

    private Iterable<E> q() {
        return this.a.g(this);
    }

    public final <K> x0<K, E> A(com.google.common.base.k<? super E, K> kVar) {
        return q1.J(q(), kVar);
    }

    public final boolean a(com.google.common.base.t<? super E> tVar) {
        return h1.b(q(), tVar);
    }

    public final boolean d(com.google.common.base.t<? super E> tVar) {
        return h1.c(q(), tVar);
    }

    public final e0<E> e(Iterable<? extends E> iterable) {
        return h(q(), iterable);
    }

    public final e0<E> f(E... eArr) {
        return h(q(), Arrays.asList(eArr));
    }

    public final boolean isEmpty() {
        return !q().iterator().hasNext();
    }

    public final <C extends Collection<? super E>> C j(C c2) {
        com.google.common.base.s.s(c2);
        Iterable<E> iterableQ = q();
        if (iterableQ instanceof Collection) {
            c2.addAll((Collection) iterableQ);
            return c2;
        }
        Iterator<E> it = iterableQ.iterator();
        while (it.hasNext()) {
            c2.add(it.next());
        }
        return c2;
    }

    public final e0<E> k(com.google.common.base.t<? super E> tVar) {
        return p(h1.e(q(), tVar));
    }

    public final <T> e0<T> l(Class<T> cls) {
        return p(h1.f(q(), cls));
    }

    public final com.google.common.base.p<E> m() {
        Iterator<E> it = q().iterator();
        return it.hasNext() ? com.google.common.base.p.e(it.next()) : com.google.common.base.p.a();
    }

    public final com.google.common.base.p<E> o(com.google.common.base.t<? super E> tVar) {
        return h1.u(q(), tVar);
    }

    public final <K> w0<K, E> r(com.google.common.base.k<? super E, K> kVar) {
        return t1.b(q(), kVar);
    }

    public final String s(com.google.common.base.l lVar) {
        return lVar.f(this);
    }

    public final int size() {
        return h1.o(q());
    }

    public final v0<E> t() {
        return v0.q(q());
    }

    public String toString() {
        return h1.s(q());
    }

    public final c1<E> u() {
        return c1.k(q());
    }

    public final e1<E> v() {
        return e1.r(q());
    }

    public final v0<E> x(Comparator<? super E> comparator) {
        return d2.from(comparator).immutableSortedCopy(q());
    }

    public final <T> e0<T> y(com.google.common.base.k<? super E, T> kVar) {
        return p(h1.t(q(), kVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> e0<T> z(com.google.common.base.k<? super E, ? extends Iterable<? extends T>> kVar) {
        return g(y(kVar));
    }

    e0(Iterable<E> iterable) {
        this.a = com.google.common.base.p.e(iterable);
    }
}
