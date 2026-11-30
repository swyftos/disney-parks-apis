package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class r0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends x<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ com.google.common.base.q c;

        a(Iterable iterable, com.google.common.base.q qVar) {
            this.b = iterable;
            this.c = qVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return s0.m(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends x<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ com.google.common.base.h c;

        b(Iterable iterable, com.google.common.base.h hVar) {
            this.b = iterable;
            this.c = hVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return s0.A(this.b.iterator(), this.c);
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : s0.a(collection, ((Iterable) com.google.common.base.p.s(iterable)).iterator());
    }

    public static <T> boolean b(Iterable<T> iterable, com.google.common.base.q<? super T> qVar) {
        return s0.b(iterable.iterator(), qVar);
    }

    public static <T> boolean c(Iterable<T> iterable, com.google.common.base.q<? super T> qVar) {
        return s0.c(iterable.iterator(), qVar);
    }

    private static <E> Collection<E> d(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : u0.j(iterable.iterator());
    }

    public static <T> Iterable<T> e(Iterable<T> iterable, com.google.common.base.q<? super T> qVar) {
        com.google.common.base.p.s(iterable);
        com.google.common.base.p.s(qVar);
        return new a(iterable, qVar);
    }

    public static <T> T f(Iterable<? extends T> iterable, com.google.common.base.q<? super T> qVar, T t) {
        return (T) s0.o(iterable.iterator(), qVar, t);
    }

    public static <T> T g(Iterable<? extends T> iterable, T t) {
        return (T) s0.r(iterable.iterator(), t);
    }

    public static <T> T h(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) s0.p(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) j(list);
    }

    public static <T> T i(Iterable<? extends T> iterable, T t) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) j(u0.a(iterable));
            }
        }
        return (T) s0.q(iterable.iterator(), t);
    }

    private static <T> T j(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T k(Iterable<T> iterable) {
        return (T) s0.s(iterable.iterator());
    }

    public static <T> boolean l(Iterable<T> iterable, com.google.common.base.q<? super T> qVar) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m((List) iterable, (com.google.common.base.q) com.google.common.base.p.s(qVar)) : s0.w(iterable.iterator(), qVar);
    }

    private static <T> boolean m(List<T> list, com.google.common.base.q<? super T> qVar) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            T t = list.get(i);
            if (!qVar.apply(t)) {
                if (i > i2) {
                    try {
                        list.set(i2, t);
                    } catch (IllegalArgumentException unused) {
                        o(list, qVar, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        o(list, qVar, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static int n(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : s0.y(iterable.iterator());
    }

    private static <T> void o(List<T> list, com.google.common.base.q<? super T> qVar, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (qVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    static Object[] p(Iterable<?> iterable) {
        return d(iterable).toArray();
    }

    public static String q(Iterable<?> iterable) {
        return s0.z(iterable.iterator());
    }

    public static <F, T> Iterable<T> r(Iterable<F> iterable, com.google.common.base.h<? super F, ? extends T> hVar) {
        com.google.common.base.p.s(iterable);
        com.google.common.base.p.s(hVar);
        return new b(iterable, hVar);
    }

    public static <T> com.google.common.base.m<T> s(Iterable<T> iterable, com.google.common.base.q<? super T> qVar) {
        return s0.B(iterable.iterator(), qVar);
    }
}
