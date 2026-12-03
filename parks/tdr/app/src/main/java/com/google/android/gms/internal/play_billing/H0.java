package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H0 extends D1 implements InterfaceC1211g2 {
    private static final H0 zzb;
    private int zzd;
    private String zze = "";

    static {
        H0 h0 = new H0();
        zzb = h0;
        D1.A(H0.class, h0);
    }

    private H0() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new H0();
        }
        I0 i0 = null;
        if (i2 == 4) {
            return new G0(i0);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
