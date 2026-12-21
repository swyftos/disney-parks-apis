package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2822x4 implements InterfaceC2730k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2753n4 f27705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f27707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27708d;

    C2822x4(InterfaceC2753n4 interfaceC2753n4, String str, Object[] objArr) {
        this.f27705a = interfaceC2753n4;
        this.f27706b = str;
        this.f27707c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f27708d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f27708d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    final String a() {
        return this.f27706b;
    }

    final Object[] b() {
        return this.f27707c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2730k4
    public final int c() {
        return (this.f27708d & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2730k4
    public final InterfaceC2753n4 zza() {
        return this.f27705a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2730k4
    public final boolean zzb() {
        return (this.f27708d & 2) == 2;
    }
}
