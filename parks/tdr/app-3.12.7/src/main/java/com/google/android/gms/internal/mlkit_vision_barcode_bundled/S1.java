package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S1 implements F1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I1 f27838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f27840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27841d;

    S1(I1 i10, String str, Object[] objArr) {
        this.f27838a = i10;
        this.f27839b = str;
        this.f27840c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f27841d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 1;
        int i13 = 13;
        while (true) {
            int i14 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f27841d = i11 | (cCharAt2 << i13);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i13;
                i13 += 13;
                i12 = i14;
            }
        }
    }

    final String a() {
        return this.f27839b;
    }

    final Object[] b() {
        return this.f27840c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.F1
    public final int c() {
        int i10 = this.f27841d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.F1
    public final I1 zza() {
        return this.f27838a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.F1
    public final boolean zzb() {
        return (this.f27841d & 2) == 2;
    }
}
