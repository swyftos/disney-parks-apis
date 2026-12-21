package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2958y0 extends C0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28758e;

    C2958y0(byte[] bArr, int i10, int i11) {
        super(bArr);
        D0.w(i10, i10 + i11, bArr.length);
        this.f28757d = i10;
        this.f28758e = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0
    protected final int M() {
        return this.f28757d;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final byte a(int i10) {
        D0.H(i10, this.f28758e);
        return this.f27744c[this.f28757d + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final byte d(int i10) {
        return this.f27744c[this.f28757d + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final int h() {
        return this.f28758e;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final void i(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f27744c, this.f28757d + i10, bArr, i11, i12);
    }
}
