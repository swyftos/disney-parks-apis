package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class H extends AbstractC3091z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final AbstractC3091z f28782f = new H(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f28783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f28784e;

    H(Object[] objArr, int i10) {
        this.f28783d = objArr;
        this.f28784e = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3091z, com.google.android.gms.internal.play_billing.AbstractC3076w
    final int a(Object[] objArr, int i10) {
        Object[] objArr2 = this.f28783d;
        int i11 = this.f28784e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final int d() {
        return this.f28784e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C3027m.a(i10, this.f28784e, "index");
        Object obj = this.f28783d[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final Object[] k() {
        return this.f28783d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28784e;
    }
}
