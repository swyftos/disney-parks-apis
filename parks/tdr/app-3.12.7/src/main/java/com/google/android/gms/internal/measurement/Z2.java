package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Z2 extends AbstractC2657b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27332a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC2721j3 f27334c;

    Z2(AbstractC2721j3 abstractC2721j3) {
        this.f27334c = abstractC2721j3;
        this.f27333b = abstractC2721j3.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27332a < this.f27333b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2673d3
    public final byte zza() {
        int i10 = this.f27332a;
        if (i10 >= this.f27333b) {
            throw new NoSuchElementException();
        }
        this.f27332a = i10 + 1;
        return this.f27334c.d(i10);
    }
}
