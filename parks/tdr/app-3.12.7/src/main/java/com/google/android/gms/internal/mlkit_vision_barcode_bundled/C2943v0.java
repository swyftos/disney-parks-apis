package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2943v0 extends AbstractC2948w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28723a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ D0 f28725c;

    C2943v0(D0 d10) {
        this.f28725c = d10;
        this.f28724b = d10.h();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28723a < this.f28724b;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2963z0
    public final byte zza() {
        int i10 = this.f28723a;
        if (i10 >= this.f28724b) {
            throw new NoSuchElementException();
        }
        this.f28723a = i10 + 1;
        return this.f28725c.d(i10);
    }
}
