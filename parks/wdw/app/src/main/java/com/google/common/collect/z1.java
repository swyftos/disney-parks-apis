package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
public final class z1 {

    static abstract class a<E> implements y1.a<E> {
        a() {
        }

        public boolean equals(Object obj) {
            if (obj instanceof y1.a) {
                y1.a aVar = (y1.a) obj;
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

    static abstract class b<E> extends w2.d<E> {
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

        abstract y1<E> h();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return h().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h().s1(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h().entrySet().size();
        }
    }

    static abstract class c<E> extends w2.d<y1.a<E>> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof y1.a) {
                y1.a aVar = (y1.a) obj;
                if (aVar.getCount() > 0 && h().count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        abstract y1<E> h();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof y1.a) {
                y1.a aVar = (y1.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return h().V(element, count, 0);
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
            t.b(i, "count");
        }

        @Override // com.google.common.collect.y1.a
        public final int getCount() {
            return this.b;
        }

        @Override // com.google.common.collect.y1.a
        public final E getElement() {
            return this.a;
        }
    }

    static final class e<E> implements Iterator<E> {
        private final y1<E> a;
        private final Iterator<y1.a<E>> b;
        private y1.a<E> c;
        private int d;
        private int e;
        private boolean f;

        e(y1<E> y1Var, Iterator<y1.a<E>> it) {
            this.a = y1Var;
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
                y1.a<E> next = this.b.next();
                this.c = next;
                int count = next.getCount();
                this.d = count;
                this.e = count;
            }
            this.d--;
            this.f = true;
            y1.a<E> aVar = this.c;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            t.d(this.f);
            if (this.e == 1) {
                this.b.remove();
            } else {
                y1<E> y1Var = this.a;
                y1.a<E> aVar = this.c;
                Objects.requireNonNull(aVar);
                y1Var.remove(aVar.getElement());
            }
            this.e--;
            this.f = false;
        }
    }

    private static <E> boolean a(y1<E> y1Var, com.google.common.collect.e<? extends E> eVar) {
        if (eVar.isEmpty()) {
            return false;
        }
        eVar.i(y1Var);
        return true;
    }

    private static <E> boolean b(y1<E> y1Var, y1<? extends E> y1Var2) {
        if (y1Var2 instanceof com.google.common.collect.e) {
            return a(y1Var, (com.google.common.collect.e) y1Var2);
        }
        if (y1Var2.isEmpty()) {
            return false;
        }
        for (y1.a<? extends E> aVar : y1Var2.entrySet()) {
            y1Var.Q(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    static <E> boolean c(y1<E> y1Var, Collection<? extends E> collection) {
        com.google.common.base.s.s(y1Var);
        com.google.common.base.s.s(collection);
        if (collection instanceof y1) {
            return b(y1Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return l1.a(y1Var, collection.iterator());
    }

    static <T> y1<T> d(Iterable<T> iterable) {
        return (y1) iterable;
    }

    static boolean e(y1<?> y1Var, Object obj) {
        if (obj == y1Var) {
            return true;
        }
        if (obj instanceof y1) {
            y1 y1Var2 = (y1) obj;
            if (y1Var.size() == y1Var2.size() && y1Var.entrySet().size() == y1Var2.entrySet().size()) {
                for (y1.a aVar : y1Var2.entrySet()) {
                    if (y1Var.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> y1.a<E> f(E e2, int i) {
        return new d(e2, i);
    }

    static int g(Iterable<?> iterable) {
        if (iterable instanceof y1) {
            return ((y1) iterable).elementSet().size();
        }
        return 11;
    }

    static <E> Iterator<E> h(y1<E> y1Var) {
        return new e(y1Var, y1Var.entrySet().iterator());
    }

    static boolean i(y1<?> y1Var, Collection<?> collection) {
        if (collection instanceof y1) {
            collection = ((y1) collection).elementSet();
        }
        return y1Var.elementSet().removeAll(collection);
    }

    static boolean j(y1<?> y1Var, Collection<?> collection) {
        com.google.common.base.s.s(collection);
        if (collection instanceof y1) {
            collection = ((y1) collection).elementSet();
        }
        return y1Var.elementSet().retainAll(collection);
    }

    static <E> int k(y1<E> y1Var, E e2, int i) {
        t.b(i, "count");
        int iCount = y1Var.count(e2);
        int i2 = i - iCount;
        if (i2 > 0) {
            y1Var.Q(e2, i2);
            return iCount;
        }
        if (i2 < 0) {
            y1Var.s1(e2, -i2);
        }
        return iCount;
    }

    static <E> boolean l(y1<E> y1Var, E e2, int i, int i2) {
        t.b(i, "oldCount");
        t.b(i2, "newCount");
        if (y1Var.count(e2) != i) {
            return false;
        }
        y1Var.L0(e2, i2);
        return true;
    }
}
