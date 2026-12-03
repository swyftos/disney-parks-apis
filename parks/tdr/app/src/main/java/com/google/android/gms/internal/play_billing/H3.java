package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H3 extends D1 implements InterfaceC1211g2 {
    private static final H3 zzb;
    private int zzd;
    private int zzf;
    private I1 zze = D1.v();
    private String zzg = "";

    static {
        H3 h3 = new H3();
        zzb = h3;
        D1.A(H3.class, h3);
    }

    private H3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new H3();
        }
        G3 g3 = null;
        if (i2 == 4) {
            return new F3(g3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
