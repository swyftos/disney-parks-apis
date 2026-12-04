package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1175z1 implements G1 {
    private final G1[] a;

    C1175z1(G1... g1Arr) {
        this.a = g1Arr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final F1 a(Class cls) {
        for (int i = 0; i < 2; i++) {
            G1 g1 = this.a[i];
            if (g1.b(cls)) {
                return g1.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
