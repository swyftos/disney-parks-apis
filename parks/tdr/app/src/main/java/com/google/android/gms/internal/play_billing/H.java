package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class H extends AbstractC1302z {
    static final AbstractC1302z f = new H(new Object[0], 0);
    final transient Object[] d;
    private final transient int e;

    H(Object[] objArr, int i) {
        this.d = objArr;
        this.e = i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1302z, com.google.android.gms.internal.play_billing.AbstractC1287w
    final int a(Object[] objArr, int i) {
        Object[] objArr2 = this.d;
        int i2 = this.e;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final int d() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C1238m.a(i, this.e, "index");
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final Object[] k() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
