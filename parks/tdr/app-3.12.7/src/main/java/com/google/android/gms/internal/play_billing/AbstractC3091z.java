package com.google.android.gms.internal.play_billing;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC3091z extends AbstractC3076w implements List, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final P f29288b = new C3081x(H.f28782f, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f29289c = 0;

    AbstractC3091z() {
    }

    static AbstractC3091z r(Object[] objArr, int i10) {
        return i10 == 0 ? H.f28782f : new H(objArr, i10);
    }

    public static AbstractC3091z s(Collection collection) {
        if (!(collection instanceof AbstractC3076w)) {
            Object[] array = collection.toArray();
            int length = array.length;
            F.a(array, length);
            return r(array, length);
        }
        AbstractC3091z abstractC3091zH = ((AbstractC3076w) collection).h();
        if (!abstractC3091zH.j()) {
            return abstractC3091zH;
        }
        Object[] array2 = abstractC3091zH.toArray();
        return r(array2, array2.length);
    }

    public static AbstractC3091z t() {
        return H.f28782f;
    }

    public static AbstractC3091z u(Object obj) {
        Object[] objArr = {"inapp"};
        F.a(objArr, 1);
        return r(objArr, 1);
    }

    public static AbstractC3091z v(Object obj, Object obj2) {
        Object[] objArr = {"subs", "inapp"};
        F.a(objArr, 2);
        return r(objArr, 2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    int a(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = get(i11);
        }
        return size;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w, java.util.AbstractCollection, java.util.Collection, java.util.Set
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
            for (int i10 = 0; i10 < size; i10++) {
                if (!C3022l.a(get(i10), list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !C3022l.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode = (iHashCode * 31) + get(i10).hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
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
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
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
    public AbstractC3091z subList(int i10, int i11) {
        C3027m.d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? H.f28782f : new C3086y(this, i10, i12);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final P listIterator(int i10) {
        C3027m.b(i10, size(), "index");
        return isEmpty() ? f29288b : new C3081x(this, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    @Deprecated
    public final AbstractC3091z h() {
        return this;
    }
}
