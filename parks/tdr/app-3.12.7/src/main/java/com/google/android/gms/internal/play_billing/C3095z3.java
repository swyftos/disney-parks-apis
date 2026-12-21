package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3095z3 extends D1 implements InterfaceC3000g2 {
    private static final C3095z3 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C3095z3 c3095z3 = new C3095z3();
        zzb = c3095z3;
        D1.A(C3095z3.class, c3095z3);
    }

    private C3095z3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C3090y3.f29287a, "zzf"});
        }
        if (i11 == 3) {
            return new C3095z3();
        }
        A3 a10 = null;
        if (i11 == 4) {
            return new C3085x3(a10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
