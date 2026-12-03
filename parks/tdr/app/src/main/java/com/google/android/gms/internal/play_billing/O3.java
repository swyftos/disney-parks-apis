package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O3 extends D1 implements InterfaceC1211g2 {
    private static final O3 zzb;
    private int zzd;
    private int zze;

    static {
        O3 o3 = new O3();
        zzb = o3;
        D1.A(O3.class, o3);
    }

    private O3() {
    }

    public static O3 F() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", M3.a});
        }
        if (i2 == 3) {
            return new O3();
        }
        N3 n3 = null;
        if (i2 == 4) {
            return new L3(n3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
