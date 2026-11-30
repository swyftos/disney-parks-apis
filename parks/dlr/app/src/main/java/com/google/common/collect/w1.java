package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class w1 {

    static abstract class a<E> implements v1.a<E> {
        a() {
        }

        public boolean equals(Object obj) {
            if (obj instanceof v1.a) {
                v1.a aVar = (v1.a) obj;
                if (getCount() == aVar.getCount() && com.google.common.base.o.a(getElement(), aVar.getElement())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            E element = getElement();
            return getCount() ^ (element == null ? 0 : element.hashCode());
        }

        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    static abstract class b<E> extends t2.d<E> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return h().containsAll(collection);
        }

        abstract v1<E> h();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return h().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h().y1(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h().entrySet().size();
        }
    }

    static abstract class c<E> extends t2.d<v1.a<E>> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof v1.a) {
                v1.a aVar = (v1.a) obj;
                if (aVar.getCount() > 0 && h().count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        abstract v1<E> h();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof v1.a) {
                v1.a aVar = (v1.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return h().W(element, count, 0);
                }
            }
            return false;
        }
    }

    static class d<E> extends a<E> implements Serializable {
        private static final long serialVersionUID = 0;
        private final E a;
        private final int b;

        d(E e, int i) {
            this.a = e;
            this.b = i;
            r.b(i, "count");
        }

        @Override // com.google.common.collect.v1.a
        public final int getCount() {
            return this.b;
        }

        @Override // com.google.common.collect.v1.a
        public final E getElement() {
            return this.a;
        }
    }

    static final class e<E> implements Iterator<E> {
        private final v1<E> a;
        private final Iterator<v1.a<E>> b;
        private v1.a<E> c;
        private int d;
        private int e;
        private boolean f;

        e(v1<E> v1Var, Iterator<v1.a<E>> it) {
            this.a = v1Var;
            this.b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.d > 0 || this.b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.d == 0) {
                v1.a<E> next = this.b.next();
                this.c = next;
                int count = next.getCount();
                this.d = count;
                this.e = count;
            }
            this.d--;
            this.f = true;
            v1.a<E> aVar = this.c;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            r.d(this.f);
            if (this.e == 1) {
                this.b.remove();
            } else {
                v1<E> v1Var = this.a;
                v1.a<E> aVar = this.c;
                Objects.requireNonNull(aVar);
                v1Var.remove(aVar.getElement());
            }
            this.e--;
            this.f = false;
        }
    }

    private static <E> boolean a(v1<E> v1Var, com.google.common.collect.e<? extends E> eVar) {
        if (eVar.isEmpty()) {
            return false;
        }
        eVar.i(v1Var);
        return true;
    }

    private static <E> boolean b(v1<E> v1Var, v1<? extends E> v1Var2) {
        if (v1Var2 instanceof com.google.common.collect.e) {
            return a(v1Var, (com.google.common.collect.e) v1Var2);
        }
        if (v1Var2.isEmpty()) {
            return false;
        }
        for (v1.a<? extends E> aVar : v1Var2.entrySet()) {
            v1Var.O(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    static <E> boolean c(v1<E> v1Var, Collection<? extends E> collection) {
        com.google.common.base.s.s(v1Var);
        com.google.common.base.s.s(collection);
        if (collection instanceof v1) {
            return b(v1Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return i1.a(v1Var, collection.iterator());
    }

    static <T> v1<T> d(Iterable<T> iterable) {
        return (v1) iterable;
    }

    static boolean e(v1<?> v1Var, Object obj) {
        if (obj == v1Var) {
            return true;
        }
        if (obj instanceof v1) {
            v1 v1Var2 = (v1) obj;
            if (v1Var.size() == v1Var2.size() && v1Var.entrySet().size() == v1Var2.entrySet().size()) {
                for (v1.a aVar : v1Var2.entrySet()) {
                    if (v1Var.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> v1.a<E> f(E e2, int i) {
        return new d(e2, i);
    }

    static int g(Iterable<?> iterable) {
        if (iterable instanceof v1) {
            return ((v1) iterable).elementSet().size();
        }
        return 11;
    }

    static <E> Iterator<E> h(v1<E> v1Var) {
        return new e(v1Var, v1Var.entrySet().iterator());
    }

    static boolean i(v1<?> v1Var, Collection<?> collection) {
        if (collection instanceof v1) {
            collection = ((v1) collection).elementSet();
        }
        return v1Var.elementSet().removeAll(collection);
    }

    static boolean j(v1<?> v1Var, Collection<?> collection) {
        com.google.common.base.s.s(collection);
        if (collection instanceof v1) {
            collection = ((v1) collection).elementSet();
        }
        return v1Var.elementSet().retainAll(collection);
    }

    static <E> int k(v1<E> v1Var, E e2, int i) {
        r.b(i, "count");
        int iCount = v1Var.count(e2);
        int i2 = i - iCount;
        if (i2 > 0) {
            v1Var.O(e2, i2);
            return iCount;
        }
        if (i2 < 0) {
            v1Var.y1(e2, -i2);
        }
        return iCount;
    }

    static <E> boolean l(v1<E> v1Var, E e2, int i, int i2) {
        r.b(i, "oldCount");
        r.b(i2, "newCount");
        if (v1Var.count(e2) != i) {
            return false;
        }
        v1Var.N0(e2, i2);
        return true;
    }
}
