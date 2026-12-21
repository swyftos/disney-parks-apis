package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T3 extends T2 implements RandomAccess, U3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T3 f27286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final U3 f27287d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27288b;

    static {
        T3 t10 = new T3(10);
        f27286c = t10;
        t10.zzb();
        f27287d = t10;
    }

    public T3() {
        this(10);
    }

    private static String g(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC2721j3 ? ((AbstractC2721j3) obj).v(Q3.f27249b) : Q3.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final void N(AbstractC2721j3 abstractC2721j3) {
        a();
        this.f27288b.add(abstractC2721j3);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        a();
        this.f27288b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        a();
        if (collection instanceof U3) {
            collection = ((U3) collection).b();
        }
        boolean zAddAll = this.f27288b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final List b() {
        return Collections.unmodifiableList(this.f27288b);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f27288b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String get(int i10) {
        Object obj = this.f27288b.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC2721j3) {
            AbstractC2721j3 abstractC2721j3 = (AbstractC2721j3) obj;
            String strV = abstractC2721j3.v(Q3.f27249b);
            if (abstractC2721j3.n()) {
                this.f27288b.set(i10, strV);
            }
            return strV;
        }
        byte[] bArr = (byte[]) obj;
        String strH = Q3.h(bArr);
        if (Q3.i(bArr)) {
            this.f27288b.set(i10, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final U3 e() {
        return c() ? new U4(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final /* bridge */ /* synthetic */ P3 f(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f27288b);
        return new T3(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final Object q(int i10) {
        return this.f27288b.get(i10);
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        Object objRemove = this.f27288b.remove(i10);
        ((AbstractList) this).modCount++;
        return g(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        a();
        return g(this.f27288b.set(i10, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27288b.size();
    }

    public T3(int i10) {
        this.f27288b = new ArrayList(i10);
    }

    private T3(ArrayList arrayList) {
        this.f27288b = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.T2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
