package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3086y extends AbstractC3091z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f29275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f29276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC3091z f29277f;

    C3086y(AbstractC3091z abstractC3091z, int i10, int i11) {
        Objects.requireNonNull(abstractC3091z);
        this.f29277f = abstractC3091z;
        this.f29275d = i10;
        this.f29276e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final int d() {
        return this.f29277f.g() + this.f29275d + this.f29276e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final int g() {
        return this.f29277f.g() + this.f29275d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C3027m.a(i10, this.f29276e, "index");
        return this.f29277f.get(i10 + this.f29275d);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final Object[] k() {
        return this.f29277f.k();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3091z
    /* JADX INFO: renamed from: n */
    public final AbstractC3091z subList(int i10, int i11) {
        C3027m.d(i10, i11, this.f29276e);
        int i12 = this.f29275d;
        return this.f29277f.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29276e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3091z, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
