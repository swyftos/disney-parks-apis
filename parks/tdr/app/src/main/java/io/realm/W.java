package io.realm;

import io.realm.internal.OsList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: RealmList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class W<E> extends AbstractList<E> implements OrderedRealmCollection<E> {
    protected Class<E> a;
    protected String b;
    private final AbstractC1625x<E> c;
    public final AbstractC1477a d;
    private List<E> e;

    /* JADX INFO: compiled from: RealmList.java */
    private class b implements Iterator<E> {
        int a;
        int b;
        int c;

        private b() {
            this.a = 0;
            this.b = -1;
            this.c = ((AbstractList) W.this).modCount;
        }

        final void a() {
            if (((AbstractList) W.this).modCount != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            W.this.k();
            a();
            return this.a != W.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            W.this.k();
            a();
            int i = this.a;
            try {
                E e = (E) W.this.get(i);
                this.b = i;
                this.a = i + 1;
                return e;
            } catch (IndexOutOfBoundsException unused) {
                a();
                throw new NoSuchElementException("Cannot access index " + i + " when size is " + W.this.size() + ". Remember to check hasNext() before using next().");
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            W.this.k();
            if (this.b < 0) {
                throw new IllegalStateException("Cannot call remove() twice. Must call next() in between.");
            }
            a();
            try {
                W.this.remove(this.b);
                int i = this.b;
                int i2 = this.a;
                if (i < i2) {
                    this.a = i2 - 1;
                }
                this.b = -1;
                this.c = ((AbstractList) W.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* JADX INFO: compiled from: RealmList.java */
    private class c extends W<E>.b implements ListIterator<E> {
        c(int i) {
            super();
            if (i >= 0 && i <= W.this.size()) {
                this.a = i;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Starting location must be a valid index: [0, ");
            sb.append(W.this.size() - 1);
            sb.append("]. Index was ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            W.this.d.i();
            a();
            try {
                int i = this.a;
                W.this.add(i, e);
                this.b = -1;
                this.a = i + 1;
                this.c = ((AbstractList) W.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.a != 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a;
        }

        @Override // java.util.ListIterator
        public E previous() {
            a();
            int i = this.a - 1;
            try {
                E e = (E) W.this.get(i);
                this.a = i;
                this.b = i;
                return e;
            } catch (IndexOutOfBoundsException unused) {
                a();
                throw new NoSuchElementException("Cannot access index less than zero. This was " + i + ". Remember to check hasPrevious() before using previous().");
            }
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.a - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            W.this.d.i();
            if (this.b < 0) {
                throw new IllegalStateException();
            }
            a();
            try {
                W.this.set(this.b, e);
                this.c = ((AbstractList) W.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    public W() {
        this.d = null;
        this.c = null;
        this.e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.d.i();
    }

    private E r(boolean z, E e) {
        if (w()) {
            k();
            if (!this.c.m()) {
                return get(0);
            }
        } else {
            List<E> list = this.e;
            if (list != null && !list.isEmpty()) {
                return this.e.get(0);
            }
        }
        if (z) {
            throw new IndexOutOfBoundsException("The list is empty.");
        }
        return e;
    }

    private AbstractC1625x<E> s(AbstractC1477a abstractC1477a, OsList osList, Class<E> cls, String str) {
        if (cls == null || v(cls)) {
            return new C1478a0(abstractC1477a, osList, cls, str);
        }
        if (cls == String.class) {
            return new C1551j0(abstractC1477a, osList, cls);
        }
        if (cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class) {
            return new C1620w(abstractC1477a, osList, cls);
        }
        if (cls == Boolean.class) {
            return new C1495d(abstractC1477a, osList, cls);
        }
        if (cls == byte[].class) {
            return new C1483b(abstractC1477a, osList, cls);
        }
        if (cls == Double.class) {
            return new C1562l(abstractC1477a, osList, cls);
        }
        if (cls == Float.class) {
            return new C1591q(abstractC1477a, osList, cls);
        }
        if (cls == Date.class) {
            return new C1519h(abstractC1477a, osList, cls);
        }
        if (cls == Decimal128.class) {
            return new C1550j(abstractC1477a, osList, cls);
        }
        if (cls == ObjectId.class) {
            return new D(abstractC1477a, osList, cls);
        }
        if (cls == UUID.class) {
            return new C1563l0(abstractC1477a, osList, cls);
        }
        if (cls == N.class) {
            return new O(abstractC1477a, osList, cls);
        }
        throw new IllegalArgumentException("Unexpected value class: " + cls.getName());
    }

    private boolean u() {
        AbstractC1625x<E> abstractC1625x = this.c;
        return abstractC1625x != null && abstractC1625x.n();
    }

    private static boolean v(Class<?> cls) {
        return Z.class.isAssignableFrom(cls);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        if (w()) {
            k();
            this.c.j(i, e);
        } else {
            this.e.add(i, e);
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (w()) {
            k();
            this.c.p();
        } else {
            this.e.clear();
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!w()) {
            return this.e.contains(obj);
        }
        this.d.i();
        if ((obj instanceof io.realm.internal.o) && ((io.realm.internal.o) obj).wd().f() == io.realm.internal.f.INSTANCE) {
            return false;
        }
        return super.contains(obj);
    }

    public E first() {
        return r(true, null);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        if (!w()) {
            return this.e.get(i);
        }
        k();
        return this.c.h(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return w() ? new b() : super.iterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public boolean n() {
        if (!w()) {
            throw new UnsupportedOperationException("This method is only available in managed mode.");
        }
        k();
        if (this.c.m()) {
            return false;
        }
        this.c.f();
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i) {
        E eRemove;
        if (w()) {
            k();
            eRemove = get(i);
            this.c.o(i);
        } else {
            eRemove = this.e.remove(i);
        }
        ((AbstractList) this).modCount++;
        return eRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        if (!w() || this.d.q0()) {
            return super.removeAll(collection);
        }
        throw new IllegalStateException("Objects can only be removed from inside a write transaction.");
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        if (!w()) {
            return this.e.set(i, e);
        }
        k();
        return this.c.q(i, e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        if (!w()) {
            return this.e.size();
        }
        k();
        return this.c.t();
    }

    OsList t() {
        return this.c.i();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (w()) {
            sb.append("RealmList<");
            String str = this.b;
            if (str != null) {
                sb.append(str);
            } else if (v(this.a)) {
                sb.append(this.d.Y().k(this.a).h());
            } else {
                Class<E> cls = this.a;
                if (cls == byte[].class) {
                    sb.append(cls.getSimpleName());
                } else {
                    sb.append(cls.getName());
                }
            }
            sb.append(">@[");
            if (!u()) {
                sb.append("invalid");
            } else if (v(this.a)) {
                while (i < size()) {
                    sb.append(((io.realm.internal.o) get(i)).wd().f().T());
                    sb.append(",");
                    i++;
                }
                if (size() > 0) {
                    sb.setLength(sb.length() - 1);
                }
            } else {
                while (i < size()) {
                    Object obj = get(i);
                    if (obj instanceof byte[]) {
                        sb.append("byte[");
                        sb.append(((byte[]) obj).length);
                        sb.append("]");
                    } else {
                        sb.append(obj);
                    }
                    sb.append(",");
                    i++;
                }
                if (size() > 0) {
                    sb.setLength(sb.length() - 1);
                }
            }
            sb.append("]");
        } else {
            sb.append("RealmList<?>@[");
            int size = size();
            while (i < size) {
                Object obj2 = get(i);
                if (obj2 instanceof Z) {
                    sb.append(System.identityHashCode(obj2));
                } else if (obj2 instanceof byte[]) {
                    sb.append("byte[");
                    sb.append(((byte[]) obj2).length);
                    sb.append("]");
                } else {
                    sb.append(obj2);
                }
                sb.append(",");
                i++;
            }
            if (size() > 0) {
                sb.setLength(sb.length() - 1);
            }
            sb.append("]");
        }
        return sb.toString();
    }

    public boolean w() {
        return this.d != null;
    }

    public RealmQuery<E> x() {
        if (!w()) {
            throw new UnsupportedOperationException("This method is only available in managed mode.");
        }
        k();
        if (this.c.g()) {
            return RealmQuery.j(this);
        }
        throw new UnsupportedOperationException("This feature is available only when the element type is implementing RealmModel.");
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i) {
        return w() ? new c(i) : super.listIterator(i);
    }

    public W(E... eArr) {
        if (eArr != null) {
            this.d = null;
            this.c = null;
            ArrayList arrayList = new ArrayList(eArr.length);
            this.e = arrayList;
            Collections.addAll(arrayList, eArr);
            return;
        }
        throw new IllegalArgumentException("The objects argument cannot be null");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        if (w()) {
            k();
            this.c.a(e);
        } else {
            this.e.add(e);
        }
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        if (w() && !this.d.q0()) {
            throw new IllegalStateException("Objects can only be removed from inside a write transaction.");
        }
        return super.remove(obj);
    }

    W(Class<E> cls, OsList osList, AbstractC1477a abstractC1477a) {
        this.a = cls;
        this.c = s(abstractC1477a, osList, cls, null);
        this.d = abstractC1477a;
    }
}
