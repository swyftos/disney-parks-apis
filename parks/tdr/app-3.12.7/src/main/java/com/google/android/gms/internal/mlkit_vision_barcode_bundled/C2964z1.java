package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2964z1 implements G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1[] f28759a;

    C2964z1(G1... g1Arr) {
        this.f28759a = g1Arr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final F1 a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            G1 g10 = this.f28759a[i10];
            if (g10.b(cls)) {
                return g10.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f28759a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
