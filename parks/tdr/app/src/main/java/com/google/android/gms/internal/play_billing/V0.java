package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V0 extends W0 {
    private int a;
    private final int b;
    final /* synthetic */ AbstractC1195d1 c;

    V0(AbstractC1195d1 abstractC1195d1) {
        Objects.requireNonNull(abstractC1195d1);
        this.c = abstractC1195d1;
        this.a = 0;
        this.b = abstractC1195d1.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // com.google.android.gms.internal.play_billing.Y0
    public final byte zza() {
        int i = this.a;
        if (i >= this.b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.d(i);
    }
}
