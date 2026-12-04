package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U4 extends AbstractList implements RandomAccess, U3 {
    private final U3 a;

    public U4(U3 u3) {
        this.a = u3;
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final void S(AbstractC0932j3 abstractC0932j3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final List b() {
        return this.a.b();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((T3) this.a).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new T4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new S4(this, i);
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final Object q(int i) {
        return this.a.q(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final U3 e() {
        return this;
    }
}
