package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2991e3 extends D1 implements InterfaceC3000g2 {
    private static final C2991e3 zzb;

    static {
        C2991e3 c2991e3 = new C2991e3();
        zzb = c2991e3;
        D1.A(C2991e3.class, c2991e3);
    }

    private C2991e3() {
    }

    public static C2991e3 F() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C2986d3 c2986d3 = null;
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C2991e3();
        }
        if (i11 == 4) {
            return new C2981c3(c2986d3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
