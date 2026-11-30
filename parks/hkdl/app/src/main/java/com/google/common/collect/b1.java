package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b1 {

    static abstract class a<E> implements a1.a<E> {
        a() {
        }

        public boolean equals(Object obj) {
            if (obj instanceof a1.a) {
                a1.a aVar = (a1.a) obj;
                if (getCount() == aVar.getCount() && com.google.common.base.l.a(getElement(), aVar.getElement())) {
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

    static abstract class b<E> extends u1.d<E> {
        b() {
        }

        abstract a1<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return a().y1(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    static abstract class c<E> extends u1.d<a1.a<E>> {
        c() {
        }

        abstract a1<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof a1.a) {
                a1.a aVar = (a1.a) obj;
                if (aVar.getCount() > 0 && a().U1(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof a1.a) {
                a1.a aVar = (a1.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return a().T(element, count, 0);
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
            p.b(i, "count");
        }

        @Override // com.google.common.collect.a1.a
        public final int getCount() {
            return this.b;
        }

        @Override // com.google.common.collect.a1.a
        public final E getElement() {
            return this.a;
        }
    }

    static final class e<E> implements Iterator<E> {
        private final a1<E> a;
        private final Iterator<a1.a<E>> b;
        private a1.a<E> c;
        private int d;
        private int e;
        private boolean f;

        e(a1<E> a1Var, Iterator<a1.a<E>> it) {
            this.a = a1Var;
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
                a1.a<E> next = this.b.next();
                this.c = next;
                int count = next.getCount();
                this.d = count;
                this.e = count;
            }
            this.d--;
            this.f = true;
            a1.a<E> aVar = this.c;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            p.d(this.f);
            if (this.e == 1) {
                this.b.remove();
            } else {
                a1<E> a1Var = this.a;
                a1.a<E> aVar = this.c;
                Objects.requireNonNull(aVar);
                a1Var.remove(aVar.getElement());
            }
            this.e--;
            this.f = false;
        }
    }

    private static <E> boolean a(a1<E> a1Var, com.google.common.collect.e<? extends E> eVar) {
        if (eVar.isEmpty()) {
            return false;
        }
        eVar.g(a1Var);
        return true;
    }

    private static <E> boolean b(a1<E> a1Var, a1<? extends E> a1Var2) {
        if (a1Var2 instanceof com.google.common.collect.e) {
            return a(a1Var, (com.google.common.collect.e) a1Var2);
        }
        if (a1Var2.isEmpty()) {
            return false;
        }
        for (a1.a<? extends E> aVar : a1Var2.entrySet()) {
            a1Var.M(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    static <E> boolean c(a1<E> a1Var, Collection<? extends E> collection) {
        com.google.common.base.p.s(a1Var);
        com.google.common.base.p.s(collection);
        if (collection instanceof a1) {
            return b(a1Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return s0.a(a1Var, collection.iterator());
    }

    static <T> a1<T> d(Iterable<T> iterable) {
        return (a1) iterable;
    }

    static boolean e(a1<?> a1Var, Object obj) {
        if (obj == a1Var) {
            return true;
        }
        if (obj instanceof a1) {
            a1 a1Var2 = (a1) obj;
            if (a1Var.size() == a1Var2.size() && a1Var.entrySet().size() == a1Var2.entrySet().size()) {
                for (a1.a aVar : a1Var2.entrySet()) {
                    if (a1Var.U1(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> a1.a<E> f(E e2, int i) {
        return new d(e2, i);
    }

    static int g(Iterable<?> iterable) {
        if (iterable instanceof a1) {
            return ((a1) iterable).C1().size();
        }
        return 11;
    }

    static <E> Iterator<E> h(a1<E> a1Var) {
        return new e(a1Var, a1Var.entrySet().iterator());
    }

    static boolean i(a1<?> a1Var, Collection<?> collection) {
        if (collection instanceof a1) {
            collection = ((a1) collection).C1();
        }
        return a1Var.C1().removeAll(collection);
    }

    static boolean j(a1<?> a1Var, Collection<?> collection) {
        com.google.common.base.p.s(collection);
        if (collection instanceof a1) {
            collection = ((a1) collection).C1();
        }
        return a1Var.C1().retainAll(collection);
    }

    static <E> int k(a1<E> a1Var, E e2, int i) {
        p.b(i, "count");
        int iU1 = a1Var.U1(e2);
        int i2 = i - iU1;
        if (i2 > 0) {
            a1Var.M(e2, i2);
            return iU1;
        }
        if (i2 < 0) {
            a1Var.y1(e2, -i2);
        }
        return iU1;
    }

    static <E> boolean l(a1<E> a1Var, E e2, int i, int i2) {
        p.b(i, "oldCount");
        p.b(i2, "newCount");
        if (a1Var.U1(e2) != i) {
            return false;
        }
        a1Var.M0(e2, i2);
        return true;
    }
}
