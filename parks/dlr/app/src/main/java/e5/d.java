package e5;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class d<T> extends ArrayList<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient c f11341a = new c();

    private void a(int i6, int i7) {
        c cVar = this.f11341a;
        if (cVar != null) {
            cVar.l(this, i6, i7);
        }
    }

    private void d(int i6, int i7) {
        c cVar = this.f11341a;
        if (cVar != null) {
            cVar.n(this, i6, i7);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t5) {
        super.add(t5);
        a(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            a(size, size() - size);
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            d(0, size);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int i6) {
        T t5 = (T) super.remove(i6);
        d(i6, 1);
        return t5;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int i6, int i7) {
        super.removeRange(i6, i7);
        d(i6, i7 - i6);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i6, T t5) {
        T t6 = (T) super.set(i6, t5);
        c cVar = this.f11341a;
        if (cVar != null) {
            cVar.k(this, i6, 1);
        }
        return t6;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i6, T t5) {
        super.add(i6, t5);
        a(i6, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection<? extends T> collection) {
        boolean zAddAll = super.addAll(i6, collection);
        if (zAddAll) {
            a(i6, collection.size());
        }
        return zAddAll;
    }
}
