package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O3 extends D1 implements InterfaceC3000g2 {
    private static final O3 zzb;
    private int zzd;
    private int zze;

    static {
        O3 o10 = new O3();
        zzb = o10;
        D1.A(O3.class, o10);
    }

    private O3() {
    }

    public static O3 F() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", M3.f28846a});
        }
        if (i11 == 3) {
            return new O3();
        }
        N3 n10 = null;
        if (i11 == 4) {
            return new L3(n10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
