package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Y0 implements G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Y0 f27911a = new Y0();

    private Y0() {
    }

    public static Y0 c() {
        return f27911a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final F1 a(Class cls) {
        if (!AbstractC2860e1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (F1) AbstractC2860e1.q(cls.asSubclass(AbstractC2860e1.class)).I(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G1
    public final boolean b(Class cls) {
        return AbstractC2860e1.class.isAssignableFrom(cls);
    }
}
