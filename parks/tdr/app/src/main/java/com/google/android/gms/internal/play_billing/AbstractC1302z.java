package com.google.android.gms.internal.play_billing;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1302z extends AbstractC1287w implements List, RandomAccess {
    private static final P b = new C1292x(H.f, 0);
    public static final /* synthetic */ int c = 0;

    AbstractC1302z() {
    }

    static AbstractC1302z r(Object[] objArr, int i) {
        return i == 0 ? H.f : new H(objArr, i);
    }

    public static AbstractC1302z s(Collection collection) {
        if (!(collection instanceof AbstractC1287w)) {
            Object[] array = collection.toArray();
            int length = array.length;
            F.a(array, length);
            return r(array, length);
        }
        AbstractC1302z abstractC1302zH = ((AbstractC1287w) collection).h();
        if (!abstractC1302zH.j()) {
            return abstractC1302zH;
        }
        Object[] array2 = abstractC1302zH.toArray();
        return r(array2, array2.length);
    }

    public static AbstractC1302z t() {
        return H.f;
    }

    public static AbstractC1302z u(Object obj) {
        Object[] objArr = {"inapp"};
        F.a(objArr, 1);
        return r(objArr, 1);
    }

    public static AbstractC1302z v(Object obj, Object obj2) {
        Object[] objArr = {"subs", "inapp"};
        F.a(objArr, 2);
        return r(objArr, 2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    int a(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = get(i2);
        }
        return size;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i = 0; i < size; i++) {
                if (!C1233l.a(get(i), list.get(i))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !C1233l.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    /* JADX INFO: renamed from: i */
    public final O iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1302z subList(int i, int i2) {
        C1238m.d(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? H.f : new C1297y(this, i, i3);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final P listIterator(int i) {
        C1238m.b(i, size(), "index");
        return isEmpty() ? b : new C1292x(this, i);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    @Deprecated
    public final AbstractC1302z h() {
        return this;
    }
}
