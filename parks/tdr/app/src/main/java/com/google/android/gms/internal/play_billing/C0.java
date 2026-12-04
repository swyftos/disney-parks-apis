package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0 extends D1 implements InterfaceC1211g2 {
    private static final C0 zzb;
    private int zzd;
    private H0 zze;
    private H0 zzf;
    private int zzg;

    static {
        C0 c0 = new C0();
        zzb = c0;
        D1.A(C0.class, c0);
    }

    private C0() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", K0.a()});
        }
        if (i2 == 3) {
            return new C0();
        }
        F0 f0 = null;
        if (i2 == 4) {
            return new B0(f0);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
