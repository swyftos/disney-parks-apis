package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T3 extends T2 implements RandomAccess, U3 {
    private static final T3 c;
    public static final U3 d;
    private final List b;

    static {
        T3 t3 = new T3(10);
        c = t3;
        t3.zzb();
        d = t3;
    }

    public T3() {
        this(10);
    }

    private static String g(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC0932j3 ? ((AbstractC0932j3) obj).v(Q3.b) : Q3.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final void S(AbstractC0932j3 abstractC0932j3) {
        a();
        this.b.add(abstractC0932j3);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        a();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        if (collection instanceof U3) {
            collection = ((U3) collection).b();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final List b() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0932j3) {
            AbstractC0932j3 abstractC0932j3 = (AbstractC0932j3) obj;
            String strV = abstractC0932j3.v(Q3.b);
            if (abstractC0932j3.n()) {
                this.b.set(i, strV);
            }
            return strV;
        }
        byte[] bArr = (byte[]) obj;
        String strH = Q3.h(bArr);
        if (Q3.i(bArr)) {
            this.b.set(i, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final U3 e() {
        return c() ? new U4(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ P3 f(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.b);
        return new T3(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final Object q(int i) {
        return this.b.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return g(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        a();
        return g(this.b.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public T3(int i) {
        this.b = new ArrayList(i);
    }

    private T3(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
