package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class T1 extends AbstractC1159w0 {
    final Y1 a;
    InterfaceC1174z0 b = a();
    final /* synthetic */ C1052a2 c;

    T1(C1052a2 c1052a2) {
        this.c = c1052a2;
        this.a = new Y1(c1052a2, null);
    }

    private final InterfaceC1174z0 a() {
        Y1 y1 = this.a;
        if (y1.hasNext()) {
            return y1.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1174z0
    public final byte zza() {
        InterfaceC1174z0 interfaceC1174z0 = this.b;
        if (interfaceC1174z0 == null) {
            throw new NoSuchElementException();
        }
        byte bZza = interfaceC1174z0.zza();
        if (!this.b.hasNext()) {
            this.b = a();
        }
        return bZza;
    }
}
