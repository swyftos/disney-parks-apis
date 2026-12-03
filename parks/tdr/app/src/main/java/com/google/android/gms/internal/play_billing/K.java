package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class K extends D {
    private final transient C c;
    private final transient AbstractC1302z d;

    K(C c, AbstractC1302z abstractC1302z) {
        this.c = c;
        this.d = abstractC1302z;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final int a(Object[] objArr, int i) {
        return this.d.a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.D, com.google.android.gms.internal.play_billing.AbstractC1287w
    public final AbstractC1302z h() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    /* JADX INFO: renamed from: i */
    public final O iterator() {
        return this.d.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.c.size();
    }
}
