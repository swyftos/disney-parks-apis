package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U4 extends AbstractList implements RandomAccess, U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U3 f27296a;

    public U4(U3 u10) {
        this.f27296a = u10;
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final void N(AbstractC2721j3 abstractC2721j3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final List b() {
        return this.f27296a.b();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((T3) this.f27296a).get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new T4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new S4(this, i10);
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final Object q(int i10) {
        return this.f27296a.q(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27296a.size();
    }

    @Override // com.google.android.gms.internal.measurement.U3
    public final U3 e() {
        return this;
    }
}
