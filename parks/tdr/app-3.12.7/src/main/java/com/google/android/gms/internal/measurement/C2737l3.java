package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2737l3 extends C2752n3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f27514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27517e;

    /* synthetic */ C2737l3(byte[] bArr, int i10, int i11, boolean z10, C2729k3 c2729k3) {
        super(null);
        this.f27517e = Integer.MAX_VALUE;
        this.f27514b = bArr;
        this.f27515c = 0;
    }

    public final int c(int i10) throws zzko {
        int i11 = this.f27517e;
        this.f27517e = 0;
        int i12 = this.f27515c + this.f27516d;
        this.f27515c = i12;
        if (i12 <= 0) {
            this.f27516d = 0;
            return i11;
        }
        this.f27516d = i12;
        this.f27515c = 0;
        return i11;
    }
}
