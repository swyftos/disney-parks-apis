package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2665c3 extends C2697g3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f27387f;

    C2665c3(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC2721j3.r(0, i11, bArr.length);
        this.f27387f = i11;
    }

    @Override // com.google.android.gms.internal.measurement.C2697g3, com.google.android.gms.internal.measurement.AbstractC2721j3
    public final byte a(int i10) {
        int i11 = this.f27387f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f27425e[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // com.google.android.gms.internal.measurement.C2697g3, com.google.android.gms.internal.measurement.AbstractC2721j3
    final byte d(int i10) {
        return this.f27425e[i10];
    }

    @Override // com.google.android.gms.internal.measurement.C2697g3, com.google.android.gms.internal.measurement.AbstractC2721j3
    public final int g() {
        return this.f27387f;
    }

    @Override // com.google.android.gms.internal.measurement.C2697g3
    protected final int w() {
        return 0;
    }
}
