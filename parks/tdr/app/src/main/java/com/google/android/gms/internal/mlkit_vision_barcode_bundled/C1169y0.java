package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1169y0 extends C0 {
    private final int d;
    private final int e;

    C1169y0(byte[] bArr, int i, int i2) {
        super(bArr);
        D0.w(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0
    protected final int L() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final byte a(int i) {
        D0.E(i, this.e);
        return this.c[this.d + i];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final byte d(int i) {
        return this.c[this.d + i];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final int h() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final void i(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.c, this.d + i, bArr, i2, i3);
    }
}
