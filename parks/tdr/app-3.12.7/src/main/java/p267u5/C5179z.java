package p267u5;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p254t5.g;
import p254t5.k;
import p254t5.m;

/* JADX INFO: renamed from: u5.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Lists.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C5179z {

    /* JADX INFO: renamed from: u5.z$a */
    /* JADX INFO: compiled from: Lists.java */
    private static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<F> f55251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g<? super F, ? extends T> f55252b;

        /* JADX INFO: renamed from: u5.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Lists.java */
        class C0513a extends X<F, T> {
            C0513a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p267u5.W
            T a(F f10) {
                return a.this.f55252b.apply(f10);
            }
        }

        a(List<F> list, g<? super F, ? extends T> gVar) {
            this.f55251a = (List) m.j(list);
            this.f55252b = (g) m.j(gVar);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return this.f55252b.apply(this.f55251a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f55251a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new C0513a(this.f55251a.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return this.f55252b.apply(this.f55251a.remove(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            this.f55251a.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f55251a.size();
        }
    }

    /* JADX INFO: renamed from: u5.z$b */
    /* JADX INFO: compiled from: Lists.java */
    private static class b<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<F> f55254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g<? super F, ? extends T> f55255b;

        /* JADX INFO: renamed from: u5.z$b$a */
        /* JADX INFO: compiled from: Lists.java */
        class a extends X<F, T> {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p267u5.W
            T a(F f10) {
                return b.this.f55255b.apply(f10);
            }
        }

        b(List<F> list, g<? super F, ? extends T> gVar) {
            this.f55254a = (List) m.j(list);
            this.f55255b = (g) m.j(gVar);
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.f55254a.listIterator(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            this.f55254a.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f55254a.size();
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
            return C5177x.e(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!k.a(list.get(i10), list2.get(i10))) {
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
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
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
        C5177x.a(arrayListF, it);
        return arrayListF;
    }

    public static <E> ArrayList<E> h(int i10) {
        C5162h.b(i10, "initialArraySize");
        return new ArrayList<>(i10);
    }

    public static <F, T> List<T> i(List<F> list, g<? super F, ? extends T> gVar) {
        return list instanceof RandomAccess ? new a(list, gVar) : new b(list, gVar);
    }
}
