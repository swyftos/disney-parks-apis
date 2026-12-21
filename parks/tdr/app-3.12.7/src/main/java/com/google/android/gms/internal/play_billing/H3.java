package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H3 extends D1 implements InterfaceC3000g2 {
    private static final H3 zzb;
    private int zzd;
    private int zzf;
    private I1 zze = D1.v();
    private String zzg = "";

    static {
        H3 h10 = new H3();
        zzb = h10;
        D1.A(H3.class, h10);
    }

    private H3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new H3();
        }
        G3 g10 = null;
        if (i11 == 4) {
            return new F3(g10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
