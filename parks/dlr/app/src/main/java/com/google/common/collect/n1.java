package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class n1 {

    private static class a<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;
        final E a;
        final E[] b;

        a(E e, E[] eArr) {
            this.a = e;
            this.b = (E[]) ((Object[]) com.google.common.base.s.s(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            com.google.common.base.s.q(i, size());
            return i == 0 ? this.a : this.b[i - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return ka0.d.h(this.b.length, 1);
        }
    }

    private static class b<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<F> a;
        final com.google.common.base.k<? super F, ? extends T> b;

        class a extends c3<F, T> {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.b3
            T a(F f) {
                return b.this.b.apply(f);
            }
        }

        b(List<F> list, com.google.common.base.k<? super F, ? extends T> kVar) {
            this.a = (List) com.google.common.base.s.s(list);
            this.b = (com.google.common.base.k) com.google.common.base.s.s(kVar);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.b.apply(this.a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new a(this.a.listIterator(i));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.b.apply(this.a.remove(i));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i, int i2) {
            this.a.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    private static class c<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;
        final List<F> a;
        final com.google.common.base.k<? super F, ? extends T> b;

        class a extends c3<F, T> {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.b3
            T a(F f) {
                return c.this.b.apply(f);
            }
        }

        c(List<F> list, com.google.common.base.k<? super F, ? extends T> kVar) {
            this.a = (List) com.google.common.base.s.s(list);
            this.b = (com.google.common.base.k) com.google.common.base.s.s(kVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new a(this.a.listIterator(i));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i, int i2) {
            this.a.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public static <E> List<E> a(E e, E[] eArr) {
        return new a(e, eArr);
    }

    static <T> List<T> b(Iterable<T> iterable) {
        return (List) iterable;
    }

    static int c(int i) {
        r.b(i, "arraySize");
        return com.google.common.primitives.g.o(((long) i) + 5 + ((long) (i / 10)));
    }

    static boolean d(List<?> list, Object obj) {
        if (obj == com.google.common.base.s.s(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return i1.i(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!com.google.common.base.o.a(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    static int e(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return f(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (com.google.common.base.o.a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int f(List<?> list, Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    static int g(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return h(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (com.google.common.base.o.a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int h(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    public static <E> ArrayList<E> i() {
        return new ArrayList<>();
    }

    public static <E> ArrayList<E> j(Iterable<? extends E> iterable) {
        com.google.common.base.s.s(iterable);
        return iterable instanceof Collection ? new ArrayList<>((Collection) iterable) : k(iterable.iterator());
    }

    public static <E> ArrayList<E> k(Iterator<? extends E> it) {
        ArrayList<E> arrayListI = i();
        i1.a(arrayListI, it);
        return arrayListI;
    }

    @SafeVarargs
    public static <E> ArrayList<E> l(E... eArr) {
        com.google.common.base.s.s(eArr);
        ArrayList<E> arrayList = new ArrayList<>(c(eArr.length));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    public static <E> LinkedList<E> m() {
        return new LinkedList<>();
    }

    public static <E> LinkedList<E> n(Iterable<? extends E> iterable) {
        LinkedList<E> linkedListM = m();
        h1.a(linkedListM, iterable);
        return linkedListM;
    }

    public static <F, T> List<T> o(List<F> list, com.google.common.base.k<? super F, ? extends T> kVar) {
        return list instanceof RandomAccess ? new b(list, kVar) : new c(list, kVar);
    }
}
