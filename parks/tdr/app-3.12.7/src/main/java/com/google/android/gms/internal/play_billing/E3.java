package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E3 extends D1 implements InterfaceC3000g2 {
    private static final E3 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C3036n3 zzg;
    private C3051q3 zzh;

    static {
        E3 e10 = new E3();
        zzb = e10;
        D1.A(E3.class, e10);
    }

    private E3() {
    }

    static /* synthetic */ void E(E3 e10, R2 r10) {
        e10.zzf = r10;
        e10.zze = 2;
    }

    static /* synthetic */ void F(E3 e10, W2 w10) {
        e10.zzf = w10;
        e10.zze = 3;
    }

    static /* synthetic */ void G(E3 e10, C2991e3 c2991e3) {
        c2991e3.getClass();
        e10.zzf = c2991e3;
        e10.zze = 7;
    }

    static /* synthetic */ void H(E3 e10, C3036n3 c3036n3) {
        c3036n3.getClass();
        e10.zzg = c3036n3;
        e10.zzd |= 1;
    }

    static /* synthetic */ void I(E3 e10, K3 k10) {
        k10.getClass();
        e10.zzf = k10;
        e10.zze = 8;
    }

    static /* synthetic */ void J(E3 e10, O3 o10) {
        e10.zzf = o10;
        e10.zze = 4;
    }

    public static C3 K() {
        return (C3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", R2.class, W2.class, O3.class, C3021k3.class, "zzh", C2991e3.class, K3.class});
        }
        if (i11 == 3) {
            return new E3();
        }
        D3 d10 = null;
        if (i11 == 4) {
            return new C3(d10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
