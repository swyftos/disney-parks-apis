package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1061c1 implements T0 {
    final int a;
    final C2 b;

    C1061c1(InterfaceC1086h1 interfaceC1086h1, int i, C2 c2, boolean z, boolean z2) {
        this.a = i;
        this.b = c2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final H1 M(H1 h1, I1 i1) {
        Z0 z0 = (Z0) h1;
        z0.n((AbstractC1071e1) i1);
        return z0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final N1 S(N1 n1, N1 n2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.a - ((C1061c1) obj).a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final C2 d() {
        return this.b;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T0
    public final D2 e() {
        return this.b.a();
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
        return this.a;
    }
}
