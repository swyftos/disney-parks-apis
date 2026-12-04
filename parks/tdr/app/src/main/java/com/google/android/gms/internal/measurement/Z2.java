package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Z2 extends AbstractC0868b3 {
    private int a = 0;
    private final int b;
    final /* synthetic */ AbstractC0932j3 c;

    Z2(AbstractC0932j3 abstractC0932j3) {
        this.c = abstractC0932j3;
        this.b = abstractC0932j3.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0884d3
    public final byte zza() {
        int i = this.a;
        if (i >= this.b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.d(i);
    }
}
