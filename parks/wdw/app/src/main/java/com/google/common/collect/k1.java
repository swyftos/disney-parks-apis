package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes34.dex */
public final class k1 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends g0<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ com.google.common.base.t c;

        a(Iterable iterable, com.google.common.base.t tVar) {
            this.b = iterable;
            this.c = tVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return l1.m(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends g0<T> {
        final /* synthetic */ Iterable b;
        final /* synthetic */ com.google.common.base.k c;

        b(Iterable iterable, com.google.common.base.k kVar) {
            this.b = iterable;
            this.c = kVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return l1.A(this.b.iterator(), this.c);
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : l1.a(collection, ((Iterable) com.google.common.base.s.s(iterable)).iterator());
    }

    public static <T> boolean b(Iterable<T> iterable, com.google.common.base.t<? super T> tVar) {
        return l1.b(iterable.iterator(), tVar);
    }

    public static <T> boolean c(Iterable<T> iterable, com.google.common.base.t<? super T> tVar) {
        return l1.c(iterable.iterator(), tVar);
    }

    private static <E> Collection<E> d(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : q1.k(iterable.iterator());
    }

    public static <T> Iterable<T> e(Iterable<T> iterable, com.google.common.base.t<? super T> tVar) {
        com.google.common.base.s.s(iterable);
        com.google.common.base.s.s(tVar);
        return new a(iterable, tVar);
    }

    public static <T> Iterable<T> f(Iterable<?> iterable, Class<T> cls) {
        com.google.common.base.s.s(iterable);
        com.google.common.base.s.s(cls);
        return e(iterable, com.google.common.base.u.g(cls));
    }

    public static <T> T g(Iterable<? extends T> iterable, com.google.common.base.t<? super T> tVar, T t) {
        return (T) l1.o(iterable.iterator(), tVar, t);
    }

    public static <T> T h(Iterable<? extends T> iterable, T t) {
        return (T) l1.r(iterable.iterator(), t);
    }

    public static <T> T i(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) l1.p(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) k(list);
    }

    public static <T> T j(Iterable<? extends T> iterable, T t) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) k(q1.b(iterable));
            }
        }
        return (T) l1.q(iterable.iterator(), t);
    }

    private static <T> T k(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T l(Iterable<T> iterable) {
        return (T) l1.s(iterable.iterator());
    }

    public static <T> boolean m(Iterable<T> iterable, com.google.common.base.t<? super T> tVar) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? n((List) iterable, (com.google.common.base.t) com.google.common.base.s.s(tVar)) : l1.w(iterable.iterator(), tVar);
    }

    private static <T> boolean n(List<T> list, com.google.common.base.t<? super T> tVar) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            T t = list.get(i);
            if (!tVar.apply(t)) {
                if (i > i2) {
                    try {
                        list.set(i2, t);
                    } catch (IllegalArgumentException unused) {
                        p(list, tVar, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        p(list, tVar, i2, i);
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

    public static int o(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : l1.y(iterable.iterator());
    }

    private static <T> void p(List<T> list, com.google.common.base.t<? super T> tVar, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (tVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    static Object[] q(Iterable<?> iterable) {
        return d(iterable).toArray();
    }

    static <T> T[] r(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) d(iterable).toArray(tArr);
    }

    public static String s(Iterable<?> iterable) {
        return l1.z(iterable.iterator());
    }

    public static <F, T> Iterable<T> t(Iterable<F> iterable, com.google.common.base.k<? super F, ? extends T> kVar) {
        com.google.common.base.s.s(iterable);
        com.google.common.base.s.s(kVar);
        return new b(iterable, kVar);
    }

    public static <T> com.google.common.base.p<T> u(Iterable<T> iterable, com.google.common.base.t<? super T> tVar) {
        return l1.B(iterable.iterator(), tVar);
    }
}
