package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class d2<T> implements Comparator<T> {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    static class a extends d2<Object> {
        private final AtomicInteger a = new AtomicInteger(0);
        private final ConcurrentMap<Object, Integer> b = e2.h(new o1()).i();

        a() {
        }

        private Integer a(Object obj) {
            Integer numPutIfAbsent;
            Integer numValueOf = this.b.get(obj);
            return (numValueOf != null || (numPutIfAbsent = this.b.putIfAbsent(obj, (numValueOf = Integer.valueOf(this.a.getAndIncrement())))) == null) ? numValueOf : numPutIfAbsent;
        }

        int b(Object obj) {
            return System.identityHashCode(obj);
        }

        @Override // com.google.common.collect.d2, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return d2.RIGHT_IS_GREATER;
            }
            if (obj2 == null) {
                return 1;
            }
            int iB = b(obj);
            int iB2 = b(obj2);
            if (iB != iB2) {
                if (iB < iB2) {
                    return d2.RIGHT_IS_GREATER;
                }
                return 1;
            }
            int iCompareTo = a(obj).compareTo(a(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    private static class b {
        static final d2<Object> a = new a();
    }

    static class c extends ClassCastException {
        private static final long serialVersionUID = 0;
        final Object a;

        c(Object obj) {
            super("Cannot compare value: " + obj);
            this.a = obj;
        }
    }

    protected d2() {
    }

    public static d2<Object> allEqual() {
        return l.a;
    }

    public static d2<Object> arbitrary() {
        return b.a;
    }

    public static <T> d2<T> explicit(List<T> list) {
        return new d0(list);
    }

    public static <T> d2<T> from(Comparator<T> comparator) {
        return comparator instanceof d2 ? (d2) comparator : new y(comparator);
    }

    public static <C extends Comparable> d2<C> natural() {
        return x1.c;
    }

    public static d2<Object> usingToString() {
        return f3.a;
    }

    @Deprecated
    public int binarySearch(List<? extends T> list, T t) {
        return Collections.binarySearch(list, t, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    public <U extends T> d2<U> compound(Comparator<? super U> comparator) {
        return new a0(this, (Comparator) com.google.common.base.s.s(comparator));
    }

    public <E extends T> List<E> greatestOf(Iterable<E> iterable, int i) {
        return reverse().leastOf(iterable, i);
    }

    public <E extends T> v0<E> immutableSortedCopy(Iterable<E> iterable) {
        return v0.G(this, iterable);
    }

    public boolean isOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E extends T> List<E> leastOf(Iterable<E> iterable, int i) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i) {
                    array = Arrays.copyOf(array, i);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i);
    }

    public <S extends T> d2<Iterable<S>> lexicographical() {
        return new j1(this);
    }

    public <E extends T> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E extends T> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <S extends T> d2<S> nullsFirst() {
        return new z1(this);
    }

    public <S extends T> d2<S> nullsLast() {
        return new a2(this);
    }

    <T2 extends T> d2<Map.Entry<T2, ?>> onKeys() {
        return (d2<Map.Entry<T2, ?>>) onResultOf(q1.p());
    }

    public <F> d2<F> onResultOf(com.google.common.base.k<F, ? extends T> kVar) {
        return new q(kVar, this);
    }

    public <S extends T> d2<S> reverse() {
        return new p2(this);
    }

    public <E extends T> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] objArrQ = h1.q(iterable);
        Arrays.sort(objArrQ, this);
        return n1.j(Arrays.asList(objArrQ));
    }

    public static <T> d2<T> compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new a0(iterable);
    }

    public static <T> d2<T> explicit(T t, T... tArr) {
        return explicit(n1.a(t, tArr));
    }

    public <E extends T> List<E> greatestOf(Iterator<E> it, int i) {
        return reverse().leastOf(it, i);
    }

    @Deprecated
    public static <T> d2<T> from(d2<T> d2Var) {
        return (d2) com.google.common.base.s.s(d2Var);
    }

    public <E extends T> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E extends T> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E max(E e, E e2) {
        return compare(e, e2) >= 0 ? e : e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E min(E e, E e2) {
        return compare(e, e2) <= 0 ? e : e2;
    }

    public <E extends T> E max(E e, E e2, E e3, E... eArr) {
        E e4 = (E) max(max(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) max(e4, e5);
        }
        return e4;
    }

    public <E extends T> E min(E e, E e2, E e3, E... eArr) {
        E e4 = (E) min(min(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) min(e4, e5);
        }
        return e4;
    }

    public <E extends T> List<E> leastOf(Iterator<E> it, int i) {
        com.google.common.base.s.s(it);
        r.b(i, "k");
        if (i == 0 || !it.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (i >= 1073741823) {
            ArrayList arrayListK = n1.k(it);
            Collections.sort(arrayListK, this);
            if (arrayListK.size() > i) {
                arrayListK.subList(i, arrayListK.size()).clear();
            }
            arrayListK.trimToSize();
            return Collections.unmodifiableList(arrayListK);
        }
        a3 a3VarA = a3.a(i, this);
        a3VarA.c(it);
        return a3VarA.f();
    }
}
