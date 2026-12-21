package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L extends AbstractC3091z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f28815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f28816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f28817f;

    L(Object[] objArr, int i10, int i11) {
        this.f28815d = objArr;
        this.f28816e = i10;
        this.f28817f = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C3027m.a(i10, this.f28817f, "index");
        Object obj = this.f28815d[i10 + i10 + this.f28816e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28817f;
    }
}
