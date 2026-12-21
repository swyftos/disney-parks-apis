package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T1 extends AbstractC2948w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Y1 f27843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    InterfaceC2963z0 f27844b = a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C2841a2 f27845c;

    T1(C2841a2 c2841a2) {
        this.f27845c = c2841a2;
        this.f27843a = new Y1(c2841a2, null);
    }

    private final InterfaceC2963z0 a() {
        Y1 y10 = this.f27843a;
        if (y10.hasNext()) {
            return y10.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27844b != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2963z0
    public final byte zza() {
        InterfaceC2963z0 interfaceC2963z0 = this.f27844b;
        if (interfaceC2963z0 == null) {
            throw new NoSuchElementException();
        }
        byte bZza = interfaceC2963z0.zza();
        if (!this.f27844b.hasNext()) {
            this.f27844b = a();
        }
        return bZza;
    }
}
