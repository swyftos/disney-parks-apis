package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X1 implements InterfaceC3050q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2985d2 f28911b = new V1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2985d2 f28912a;

    public X1() {
        C3088y1 c3088y1C = C3088y1.c();
        int i10 = C3030m2.f29161d;
        W1 w10 = new W1(c3088y1C, f28911b);
        byte[] bArr = J1.f28800b;
        this.f28912a = w10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3050q2
    public final InterfaceC3045p2 a(Class cls) {
        int i10 = C3054r2.f29190b;
        if (!D1.class.isAssignableFrom(cls)) {
            int i11 = C3030m2.f29161d;
        }
        InterfaceC2980c2 interfaceC2980c2A = this.f28912a.a(cls);
        if (interfaceC2980c2A.zzb()) {
            int i12 = C3030m2.f29161d;
            return C3015j2.j(C3054r2.r(), C3053r1.a(), interfaceC2980c2A.zza());
        }
        int i13 = C3030m2.f29161d;
        return C3010i2.A(cls, interfaceC2980c2A, C3025l2.a(), S1.a(), C3054r2.r(), interfaceC2980c2A.c() + (-1) != 1 ? C3053r1.a() : null, C2975b2.a());
    }
}
