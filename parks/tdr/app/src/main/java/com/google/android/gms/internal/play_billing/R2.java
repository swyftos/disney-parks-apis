package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R2 extends D1 implements InterfaceC1211g2 {
    private static final R2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private C1187b3 zzh;
    private int zzi;

    static {
        R2 r2 = new R2();
        zzb = r2;
        D1.A(R2.class, r2);
    }

    private R2() {
    }

    public static R2 E(byte[] bArr, C1250o1 c1250o1) throws zzfq {
        return (R2) D1.t(zzb, bArr, c1250o1);
    }

    static /* synthetic */ void G(R2 r2, EnumC1212g3 enumC1212g3) {
        r2.zzi = enumC1212g3.zza();
        r2.zzd |= 4;
    }

    static /* synthetic */ void H(R2 r2, C1187b3 c1187b3) {
        c1187b3.getClass();
        r2.zzh = c1187b3;
        r2.zzd |= 2;
    }

    static /* synthetic */ void I(R2 r2, B3 b3) {
        b3.getClass();
        r2.zzf = b3;
        r2.zze = 7;
    }

    static /* synthetic */ void J(R2 r2, R3 r3) {
        r3.getClass();
        r2.zzf = r3;
        r2.zze = 6;
    }

    static /* synthetic */ void K(R2 r2, int i) {
        r2.zzg = i - 1;
        r2.zzd |= 1;
    }

    public static P2 L() {
        return (P2) zzb.p();
    }

    public final B3 F() {
        return this.zze == 7 ? (B3) this.zzf : B3.G();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", S2.a, "zzh", C1281u3.class, "zzi", C1207f3.a, R3.class, B3.class});
        }
        if (i2 == 3) {
            return new R2();
        }
        Q2 q2 = null;
        if (i2 == 4) {
            return new P2(q2);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
