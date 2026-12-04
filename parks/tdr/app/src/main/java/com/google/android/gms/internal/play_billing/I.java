package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class I extends AbstractC1302z {
    final /* synthetic */ J d;

    I(J j) {
        Objects.requireNonNull(j);
        this.d = j;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        J j = this.d;
        C1238m.a(i, j.e, "index");
        int i2 = i + i;
        Object obj = j.d[i2];
        Objects.requireNonNull(obj);
        Object obj2 = j.d[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    public final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d.e;
    }
}
