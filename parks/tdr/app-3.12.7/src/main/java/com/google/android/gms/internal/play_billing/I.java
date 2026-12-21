package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I extends AbstractC3091z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ J f28786d;

    I(J j10) {
        Objects.requireNonNull(j10);
        this.f28786d = j10;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        J j10 = this.f28786d;
        C3027m.a(i10, j10.f28797e, "index");
        int i11 = i10 + i10;
        Object obj = j10.f28796d[i11];
        Objects.requireNonNull(obj);
        Object obj2 = j10.f28796d[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    public final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28786d.f28797e;
    }
}
