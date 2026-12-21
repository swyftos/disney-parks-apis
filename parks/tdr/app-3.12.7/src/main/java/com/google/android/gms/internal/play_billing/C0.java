package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C0 extends D1 implements InterfaceC3000g2 {
    private static final C0 zzb;
    private int zzd;
    private H0 zze;
    private H0 zzf;
    private int zzg;

    static {
        C0 c10 = new C0();
        zzb = c10;
        D1.A(C0.class, c10);
    }

    private C0() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", K0.a()});
        }
        if (i11 == 3) {
            return new C0();
        }
        F0 f10 = null;
        if (i11 == 4) {
            return new B0(f10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
