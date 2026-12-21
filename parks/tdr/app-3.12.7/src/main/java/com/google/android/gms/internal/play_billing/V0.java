package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V0 extends W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC2984d1 f28901c;

    V0(AbstractC2984d1 abstractC2984d1) {
        Objects.requireNonNull(abstractC2984d1);
        this.f28901c = abstractC2984d1;
        this.f28899a = 0;
        this.f28900b = abstractC2984d1.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28899a < this.f28900b;
    }

    @Override // com.google.android.gms.internal.play_billing.Y0
    public final byte zza() {
        int i10 = this.f28899a;
        if (i10 >= this.f28900b) {
            throw new NoSuchElementException();
        }
        this.f28899a = i10 + 1;
        return this.f28901c.d(i10);
    }
}
