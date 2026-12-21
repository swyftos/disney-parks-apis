package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A1 implements InterfaceC2851c2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final G1 f27736b = new C2959y1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1 f27737a;

    public A1() {
        Y0 y0C = Y0.c();
        int i10 = Q1.f27831d;
        C2964z1 c2964z1 = new C2964z1(y0C, f27736b);
        byte[] bArr = C2900m1.f28630b;
        this.f27737a = c2964z1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2851c2
    public final InterfaceC2846b2 a(Class cls) {
        int i10 = C2856d2.f28602b;
        if (!AbstractC2860e1.class.isAssignableFrom(cls)) {
            int i11 = Q1.f27831d;
        }
        F1 f1A = this.f27737a.a(cls);
        if (f1A.zzb()) {
            int i12 = Q1.f27831d;
            return M1.j(C2856d2.r(), S0.a(), f1A.zza());
        }
        int i13 = Q1.f27831d;
        return L1.A(cls, f1A, P1.a(), C2949w1.a(), C2856d2.r(), f1A.c() + (-1) != 1 ? S0.a() : null, E1.a());
    }
}
