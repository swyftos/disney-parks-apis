package p063v5;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p059u5.g;
import p059u5.k;
import p059u5.m;

/* JADX INFO: renamed from: v5.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Lists.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1931z {

    /* JADX INFO: renamed from: v5.z$a */
    /* JADX INFO: compiled from: Lists.java */
    private static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        final List<F> a;
        final g<? super F, ? extends T> b;

        /* JADX INFO: renamed from: v5.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Lists.java */
        class C0118a extends X<F, T> {
            C0118a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p063v5.W
            T a(F f) {
                return a.this.b.apply(f);
            }
        }

        a(List<F> list, g<? super F, ? extends T> gVar) {
            this.a = (List) m.j(list);
            this.b = (g) m.j(gVar);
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
            return new C0118a(this.a.listIterator(i));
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

    /* JADX INFO: renamed from: v5.z$b */
    /* JADX INFO: compiled from: Lists.java */
    private static class b<F, T> extends AbstractSequentialList<T> implements Serializable {
        final List<F> a;
        final g<? super F, ? extends T> b;

        /* JADX INFO: renamed from: v5.z$b$a */
        /* JADX INFO: compiled from: Lists.java */
        class a extends X<F, T> {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p063v5.W
            T a(F f) {
                return b.this.b.apply(f);
            }
        }

        b(List<F> list, g<? super F, ? extends T> gVar) {
            this.a = (List) m.j(list);
            this.b = (g) m.j(gVar);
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

    static boolean a(List<?> list, Object obj) {
        if (obj == m.j(list)) {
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
            return C1929x.e(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!k.a(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    static int b(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (k.a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int c(List<?> list, Object obj) {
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

    static int d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (k.a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int e(List<?> list, Object obj) {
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

    public static <E> ArrayList<E> f() {
        return new ArrayList<>();
    }

    public static <E> ArrayList<E> g(Iterator<? extends E> it) {
        ArrayList<E> arrayListF = f();
        C1929x.a(arrayListF, it);
        return arrayListF;
    }

    public static <E> ArrayList<E> h(int i) {
        C1914h.b(i, "initialArraySize");
        return new ArrayList<>(i);
    }

    public static <F, T> List<T> i(List<F> list, g<? super F, ? extends T> gVar) {
        return list instanceof RandomAccess ? new a(list, gVar) : new b(list, gVar);
    }
}
