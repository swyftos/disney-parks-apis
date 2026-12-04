package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0876c3 extends C0908g3 {
    private final int f;

    C0876c3(byte[] bArr, int i, int i2) {
        super(bArr);
        AbstractC0932j3.r(0, i2, bArr.length);
        this.f = i2;
    }

    @Override // com.google.android.gms.internal.measurement.C0908g3, com.google.android.gms.internal.measurement.AbstractC0932j3
    public final byte a(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.e[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.measurement.C0908g3, com.google.android.gms.internal.measurement.AbstractC0932j3
    final byte d(int i) {
        return this.e[i];
    }

    @Override // com.google.android.gms.internal.measurement.C0908g3, com.google.android.gms.internal.measurement.AbstractC0932j3
    public final int g() {
        return this.f;
    }

    @Override // com.google.android.gms.internal.measurement.C0908g3
    protected final int w() {
        return 0;
    }
}
