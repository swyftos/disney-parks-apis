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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W<E> extends AbstractList<E> implements OrderedRealmCollection<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Class<E> f34641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f34642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC3606x<E> f34643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC3452a f34644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<E> f34645e;

    /* JADX INFO: compiled from: RealmList.java */
    private class b implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f34647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f34648c;

        private b() {
            this.f34646a = 0;
            this.f34647b = -1;
            this.f34648c = ((AbstractList) W.this).modCount;
        }

        final void a() {
            if (((AbstractList) W.this).modCount != this.f34648c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            W.this.k();
            a();
            return this.f34646a != W.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            W.this.k();
            a();
            int i10 = this.f34646a;
            try {
                E e10 = (E) W.this.get(i10);
                this.f34647b = i10;
                this.f34646a = i10 + 1;
                return e10;
            } catch (IndexOutOfBoundsException unused) {
                a();
                throw new NoSuchElementException("Cannot access index " + i10 + " when size is " + W.this.size() + ". Remember to check hasNext() before using next().");
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            W.this.k();
            if (this.f34647b < 0) {
                throw new IllegalStateException("Cannot call remove() twice. Must call next() in between.");
            }
            a();
            try {
                W.this.remove(this.f34647b);
                int i10 = this.f34647b;
                int i11 = this.f34646a;
                if (i10 < i11) {
                    this.f34646a = i11 - 1;
                }
                this.f34647b = -1;
                this.f34648c = ((AbstractList) W.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* JADX INFO: compiled from: RealmList.java */
    private class c extends W<E>.b implements ListIterator<E> {
        c(int i10) {
            super();
            if (i10 >= 0 && i10 <= W.this.size()) {
                this.f34646a = i10;
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Starting location must be a valid index: [0, ");
            sb2.append(W.this.size() - 1);
            sb2.append("]. Index was ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }

        @Override // java.util.ListIterator
        public void add(E e10) {
            W.this.f34644d.i();
            a();
            try {
                int i10 = this.f34646a;
                W.this.add(i10, e10);
                this.f34647b = -1;
                this.f34646a = i10 + 1;
                this.f34648c = ((AbstractList) W.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f34646a != 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f34646a;
        }

        @Override // java.util.ListIterator
        public E previous() {
            a();
            int i10 = this.f34646a - 1;
            try {
                E e10 = (E) W.this.get(i10);
                this.f34646a = i10;
                this.f34647b = i10;
                return e10;
            } catch (IndexOutOfBoundsException unused) {
                a();
                throw new NoSuchElementException("Cannot access index less than zero. This was " + i10 + ". Remember to check hasPrevious() before using previous().");
            }
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f34646a - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e10) {
            W.this.f34644d.i();
            if (this.f34647b < 0) {
                throw new IllegalStateException();
            }
            a();
            try {
                W.this.set(this.f34647b, e10);
                this.f34648c = ((AbstractList) W.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    public W() {
        this.f34644d = null;
        this.f34643c = null;
        this.f34645e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.f34644d.i();
    }

    private E r(boolean z10, E e10) {
        if (w()) {
            k();
            if (!this.f34643c.m()) {
                return get(0);
            }
        } else {
            List<E> list = this.f34645e;
            if (list != null && !list.isEmpty()) {
                return this.f34645e.get(0);
            }
        }
        if (z10) {
            throw new IndexOutOfBoundsException("The list is empty.");
        }
        return e10;
    }

    private AbstractC3606x<E> s(AbstractC3452a abstractC3452a, OsList osList, Class<E> cls, String str) {
        if (cls == null || v(cls)) {
            return new C3453a0(abstractC3452a, osList, cls, str);
        }
        if (cls == String.class) {
            return new C3526j0(abstractC3452a, osList, cls);
        }
        if (cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class) {
            return new C3601w(abstractC3452a, osList, cls);
        }
        if (cls == Boolean.class) {
            return new C3470d(abstractC3452a, osList, cls);
        }
        if (cls == byte[].class) {
            return new C3458b(abstractC3452a, osList, cls);
        }
        if (cls == Double.class) {
            return new C3537l(abstractC3452a, osList, cls);
        }
        if (cls == Float.class) {
            return new C3567q(abstractC3452a, osList, cls);
        }
        if (cls == Date.class) {
            return new C3494h(abstractC3452a, osList, cls);
        }
        if (cls == Decimal128.class) {
            return new C3525j(abstractC3452a, osList, cls);
        }
        if (cls == ObjectId.class) {
            return new D(abstractC3452a, osList, cls);
        }
        if (cls == UUID.class) {
            return new C3538l0(abstractC3452a, osList, cls);
        }
        if (cls == N.class) {
            return new O(abstractC3452a, osList, cls);
        }
        throw new IllegalArgumentException("Unexpected value class: " + cls.getName());
    }

    private boolean u() {
        AbstractC3606x<E> abstractC3606x = this.f34643c;
        return abstractC3606x != null && abstractC3606x.n();
    }

    private static boolean v(Class<?> cls) {
        return Z.class.isAssignableFrom(cls);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        if (w()) {
            k();
            this.f34643c.j(i10, e10);
        } else {
            this.f34645e.add(i10, e10);
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (w()) {
            k();
            this.f34643c.p();
        } else {
            this.f34645e.clear();
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!w()) {
            return this.f34645e.contains(obj);
        }
        this.f34644d.i();
        if ((obj instanceof io.realm.internal.o) && ((io.realm.internal.o) obj).Kd().f() == io.realm.internal.f.INSTANCE) {
            return false;
        }
        return super.contains(obj);
    }

    public E first() {
        return r(true, null);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        if (!w()) {
            return this.f34645e.get(i10);
        }
        k();
        return this.f34643c.h(i10);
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
        if (this.f34643c.m()) {
            return false;
        }
        this.f34643c.f();
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i10) {
        E eRemove;
        if (w()) {
            k();
            eRemove = get(i10);
            this.f34643c.o(i10);
        } else {
            eRemove = this.f34645e.remove(i10);
        }
        ((AbstractList) this).modCount++;
        return eRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        if (!w() || this.f34644d.m0()) {
            return super.removeAll(collection);
        }
        throw new IllegalStateException("Objects can only be removed from inside a write transaction.");
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        if (!w()) {
            return this.f34645e.set(i10, e10);
        }
        k();
        return this.f34643c.q(i10, e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        if (!w()) {
            return this.f34645e.size();
        }
        k();
        return this.f34643c.t();
    }

    OsList t() {
        return this.f34643c.i();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (w()) {
            sb2.append("RealmList<");
            String str = this.f34642b;
            if (str != null) {
                sb2.append(str);
            } else if (v(this.f34641a)) {
                sb2.append(this.f34644d.W().k(this.f34641a).h());
            } else {
                Class<E> cls = this.f34641a;
                if (cls == byte[].class) {
                    sb2.append(cls.getSimpleName());
                } else {
                    sb2.append(cls.getName());
                }
            }
            sb2.append(">@[");
            if (!u()) {
                sb2.append("invalid");
            } else if (v(this.f34641a)) {
                while (i10 < size()) {
                    sb2.append(((io.realm.internal.o) get(i10)).Kd().f().S());
                    sb2.append(",");
                    i10++;
                }
                if (size() > 0) {
                    sb2.setLength(sb2.length() - 1);
                }
            } else {
                while (i10 < size()) {
                    Object obj = get(i10);
                    if (obj instanceof byte[]) {
                        sb2.append("byte[");
                        sb2.append(((byte[]) obj).length);
                        sb2.append("]");
                    } else {
                        sb2.append(obj);
                    }
                    sb2.append(",");
                    i10++;
                }
                if (size() > 0) {
                    sb2.setLength(sb2.length() - 1);
                }
            }
            sb2.append("]");
        } else {
            sb2.append("RealmList<?>@[");
            int size = size();
            while (i10 < size) {
                Object obj2 = get(i10);
                if (obj2 instanceof Z) {
                    sb2.append(System.identityHashCode(obj2));
                } else if (obj2 instanceof byte[]) {
                    sb2.append("byte[");
                    sb2.append(((byte[]) obj2).length);
                    sb2.append("]");
                } else {
                    sb2.append(obj2);
                }
                sb2.append(",");
                i10++;
            }
            if (size() > 0) {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.append("]");
        }
        return sb2.toString();
    }

    public boolean w() {
        return this.f34644d != null;
    }

    public RealmQuery<E> x() {
        if (!w()) {
            throw new UnsupportedOperationException("This method is only available in managed mode.");
        }
        k();
        if (this.f34643c.g()) {
            return RealmQuery.j(this);
        }
        throw new UnsupportedOperationException("This feature is available only when the element type is implementing RealmModel.");
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i10) {
        return w() ? new c(i10) : super.listIterator(i10);
    }

    public W(E... eArr) {
        if (eArr != null) {
            this.f34644d = null;
            this.f34643c = null;
            ArrayList arrayList = new ArrayList(eArr.length);
            this.f34645e = arrayList;
            Collections.addAll(arrayList, eArr);
            return;
        }
        throw new IllegalArgumentException("The objects argument cannot be null");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        if (w()) {
            k();
            this.f34643c.a(e10);
        } else {
            this.f34645e.add(e10);
        }
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        if (w() && !this.f34644d.m0()) {
            throw new IllegalStateException("Objects can only be removed from inside a write transaction.");
        }
        return super.remove(obj);
    }

    W(Class<E> cls, OsList osList, AbstractC3452a abstractC3452a) {
        this.f34641a = cls;
        this.f34643c = s(abstractC3452a, osList, cls, null);
        this.f34644d = abstractC3452a;
    }
}
