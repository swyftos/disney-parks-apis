package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class A1 implements InterfaceC1062c2 {
    private static final G1 b = new C1170y1();
    private final G1 a;

    public A1() {
        Y0 y0C = Y0.c();
        int i = Q1.d;
        C1175z1 c1175z1 = new C1175z1(y0C, b);
        byte[] bArr = C1111m1.b;
        this.a = c1175z1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1062c2
    public final InterfaceC1057b2 a(Class cls) {
        int i = C1067d2.b;
        if (!AbstractC1071e1.class.isAssignableFrom(cls)) {
            int i2 = Q1.d;
        }
        F1 f1A = this.a.a(cls);
        if (f1A.zzb()) {
            int i3 = Q1.d;
            return M1.j(C1067d2.r(), S0.a(), f1A.zza());
        }
        int i4 = Q1.d;
        return L1.A(cls, f1A, P1.a(), C1160w1.a(), C1067d2.r(), f1A.c() + (-1) != 1 ? S0.a() : null, E1.a());
    }
}
