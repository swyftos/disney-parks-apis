package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E3 extends D1 implements InterfaceC1211g2 {
    private static final E3 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C1247n3 zzg;
    private C1262q3 zzh;

    static {
        E3 e3 = new E3();
        zzb = e3;
        D1.A(E3.class, e3);
    }

    private E3() {
    }

    static /* synthetic */ void E(E3 e3, R2 r2) {
        e3.zzf = r2;
        e3.zze = 2;
    }

    static /* synthetic */ void F(E3 e3, W2 w2) {
        e3.zzf = w2;
        e3.zze = 3;
    }

    static /* synthetic */ void G(E3 e3, C1202e3 c1202e3) {
        c1202e3.getClass();
        e3.zzf = c1202e3;
        e3.zze = 7;
    }

    static /* synthetic */ void H(E3 e3, C1247n3 c1247n3) {
        c1247n3.getClass();
        e3.zzg = c1247n3;
        e3.zzd |= 1;
    }

    static /* synthetic */ void I(E3 e3, K3 k3) {
        k3.getClass();
        e3.zzf = k3;
        e3.zze = 8;
    }

    static /* synthetic */ void J(E3 e3, O3 o3) {
        e3.zzf = o3;
        e3.zze = 4;
    }

    public static C3 K() {
        return (C3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", R2.class, W2.class, O3.class, C1232k3.class, "zzh", C1202e3.class, K3.class});
        }
        if (i2 == 3) {
            return new E3();
        }
        D3 d3 = null;
        if (i2 == 4) {
            return new C3(d3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
