package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2850c1 implements T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f27929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C2 f27930b;

    C2850c1(InterfaceC2875h1 interfaceC2875h1, int i10, C2 c10, boolean z10, boolean z11) {
        this.f27929a = i10;
        this.f27930b = c10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final H1 N(H1 h10, I1 i10) {
        Z0 z10 = (Z0) h10;
        z10.n((AbstractC2860e1) i10);
        return z10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final N1 U(N1 n10, N1 n11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f27929a - ((C2850c1) obj).f27929a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final C2 d() {
        return this.f27930b;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final D2 e() {
        return this.f27930b.a();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final boolean h() {
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final int zza() {
        return this.f27929a;
    }
}
