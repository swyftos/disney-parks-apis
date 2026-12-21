package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class F0 extends H0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27783d;

    /* synthetic */ F0(byte[] bArr, int i10, int i11, boolean z10, E0 e10) {
        super(null);
        this.f27783d = Integer.MAX_VALUE;
        this.f27781b = 0;
    }

    public final int c(int i10) throws zzer {
        int i11 = this.f27783d;
        this.f27783d = 0;
        int i12 = this.f27781b + this.f27782c;
        this.f27781b = i12;
        if (i12 <= 0) {
            this.f27782c = 0;
            return i11;
        }
        this.f27782c = i12;
        this.f27781b = 0;
        return i11;
    }
}
