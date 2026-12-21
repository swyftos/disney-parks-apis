package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2989e1 extends C2999g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29093d;

    /* synthetic */ C2989e1(byte[] bArr, int i10, int i11, boolean z10, C2994f1 c2994f1) {
        super(null);
        this.f29093d = Integer.MAX_VALUE;
        this.f29091b = 0;
    }

    public final int c(int i10) throws zzfq {
        int i11 = this.f29093d;
        this.f29093d = 0;
        int i12 = this.f29091b + this.f29092c;
        this.f29091b = i12;
        if (i12 <= 0) {
            this.f29092c = 0;
            return i11;
        }
        this.f29092c = i12;
        this.f29091b = 0;
        return i11;
    }
}
