package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Y0 implements G1 {
    private static final Y0 a = new Y0();

    private Y0() {
    }

    public static Y0 c() {
        return a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final F1 a(Class cls) {
        if (!AbstractC1071e1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (F1) AbstractC1071e1.q(cls.asSubclass(AbstractC1071e1.class)).I(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final boolean b(Class cls) {
        return AbstractC1071e1.class.isAssignableFrom(cls);
    }
}
