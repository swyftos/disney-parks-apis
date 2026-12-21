package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3040o2 implements InterfaceC2980c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2995f2 f29178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f29180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29181d;

    C3040o2(InterfaceC2995f2 interfaceC2995f2, String str, Object[] objArr) {
        this.f29178a = interfaceC2995f2;
        this.f29179b = str;
        this.f29180c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f29181d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f29181d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    final String a() {
        return this.f29179b;
    }

    final Object[] b() {
        return this.f29180c;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2980c2
    public final int c() {
        int i10 = this.f29181d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2980c2
    public final InterfaceC2995f2 zza() {
        return this.f29178a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2980c2
    public final boolean zzb() {
        return (this.f29181d & 2) == 2;
    }
}
