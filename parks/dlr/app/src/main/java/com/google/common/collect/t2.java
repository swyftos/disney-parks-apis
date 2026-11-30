package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class t2 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    class a<E> extends e<E> {
        final /* synthetic */ Set a;
        final /* synthetic */ Set b;

        /* JADX INFO: renamed from: com.google.common.collect.t2$a$a, reason: collision with other inner class name */
        class C0014a extends com.google.common.collect.b<E> {
            final Iterator<E> c;

            C0014a() {
                this.c = a.this.a.iterator();
            }

            @Override // com.google.common.collect.b
            protected E a() {
                while (this.c.hasNext()) {
                    E next = this.c.next();
                    if (a.this.b.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.a = set;
            this.b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d3<E> iterator() {
            return new C0014a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.a.contains(obj) && this.b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.a.containsAll(collection) && this.b.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.b, this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.b.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }
    }

    private static class b<E> extends s.a<E> implements Set<E> {
        b(Set<E> set, com.google.common.base.t<? super E> tVar) {
            super(set, tVar);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return t2.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return t2.d(this);
        }
    }

    private static class c<E> extends b<E> implements SortedSet<E> {
        c(SortedSet<E> sortedSet, com.google.common.base.t<? super E> tVar) {
            super(sortedSet, tVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.a).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) i1.n(this.a.iterator(), this.b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e) {
            return new c(((SortedSet) this.a).headSet(e), this.b);
        }

        @Override // java.util.SortedSet
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.a;
            while (true) {
                E e = (Object) sortedSetHeadSet.last();
                if (this.b.apply(e)) {
                    return e;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e, E e2) {
            return new c(((SortedSet) this.a).subSet(e, e2), this.b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e) {
            return new c(((SortedSet) this.a).tailSet(e), this.b);
        }
    }

    static abstract class d<E> extends AbstractSet<E> {
        d() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return t2.q(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) com.google.common.base.s.s(collection));
        }
    }

    public static abstract class e<E> extends AbstractSet<E> {
        /* synthetic */ e(s2 s2Var) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        private e() {
        }
    }

    static boolean a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <E> Set<E> b(Set<E> set, com.google.common.base.t<? super E> tVar) {
        if (set instanceof SortedSet) {
            return c((SortedSet) set, tVar);
        }
        if (!(set instanceof b)) {
            return new b((Set) com.google.common.base.s.s(set), (com.google.common.base.t) com.google.common.base.s.s(tVar));
        }
        b bVar = (b) set;
        return new b((Set) bVar.a, com.google.common.base.u.c(bVar.b, tVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> c(SortedSet<E> sortedSet, com.google.common.base.t<? super E> tVar) {
        if (!(sortedSet instanceof b)) {
            return new c((SortedSet) com.google.common.base.s.s(sortedSet), (com.google.common.base.t) com.google.common.base.s.s(tVar));
        }
        b bVar = (b) sortedSet;
        return new c((SortedSet) bVar.a, com.google.common.base.u.c(bVar.b, tVar));
    }

    static int d(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static <E> e<E> e(Set<E> set, Set<?> set2) {
        com.google.common.base.s.t(set, "set1");
        com.google.common.base.s.t(set2, "set2");
        return new a(set, set2);
    }

    public static <E> Set<E> f() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static <E> HashSet<E> g() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> h(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? new HashSet<>((Collection) iterable) : i(iterable.iterator());
    }

    public static <E> HashSet<E> i(Iterator<? extends E> it) {
        HashSet<E> hashSetG = g();
        i1.a(hashSetG, it);
        return hashSetG;
    }

    public static <E> HashSet<E> j(E... eArr) {
        HashSet<E> hashSetK = k(eArr.length);
        Collections.addAll(hashSetK, eArr);
        return hashSetK;
    }

    public static <E> HashSet<E> k(int i) {
        return new HashSet<>(q1.f(i));
    }

    public static <E> Set<E> l() {
        return Collections.newSetFromMap(q1.w());
    }

    public static <E> LinkedHashSet<E> m() {
        return new LinkedHashSet<>();
    }

    public static <E> LinkedHashSet<E> n(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet<>((Collection) iterable);
        }
        LinkedHashSet<E> linkedHashSetM = m();
        h1.a(linkedHashSetM, iterable);
        return linkedHashSetM;
    }

    public static <E extends Comparable> TreeSet<E> o() {
        return new TreeSet<>();
    }

    public static <E> TreeSet<E> p(Comparator<? super E> comparator) {
        return new TreeSet<>((Comparator) com.google.common.base.s.s(comparator));
    }

    static boolean q(Set<?> set, Collection<?> collection) {
        com.google.common.base.s.s(collection);
        if (collection instanceof v1) {
            collection = ((v1) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? r(set, collection.iterator()) : i1.v(set.iterator(), collection);
    }

    static boolean r(Set<?> set, Iterator<?> it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
