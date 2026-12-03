package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1297y extends AbstractC1302z {
    final transient int d;
    final transient int e;
    final /* synthetic */ AbstractC1302z f;

    C1297y(AbstractC1302z abstractC1302z, int i, int i2) {
        Objects.requireNonNull(abstractC1302z);
        this.f = abstractC1302z;
        this.d = i;
        this.e = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final int d() {
        return this.f.g() + this.d + this.e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final int g() {
        return this.f.g() + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C1238m.a(i, this.e, "index");
        return this.f.get(i + this.d);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final Object[] k() {
        return this.f.k();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1302z
    /* JADX INFO: renamed from: n */
    public final AbstractC1302z subList(int i, int i2) {
        C1238m.d(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1302z, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
