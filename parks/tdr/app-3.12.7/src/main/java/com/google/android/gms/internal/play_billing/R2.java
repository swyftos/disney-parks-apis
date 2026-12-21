package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R2 extends D1 implements InterfaceC3000g2 {
    private static final R2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private C2976b3 zzh;
    private int zzi;

    static {
        R2 r10 = new R2();
        zzb = r10;
        D1.A(R2.class, r10);
    }

    private R2() {
    }

    public static R2 E(byte[] bArr, C3039o1 c3039o1) throws zzfq {
        return (R2) D1.t(zzb, bArr, c3039o1);
    }

    static /* synthetic */ void G(R2 r10, EnumC3001g3 enumC3001g3) {
        r10.zzi = enumC3001g3.zza();
        r10.zzd |= 4;
    }

    static /* synthetic */ void H(R2 r10, C2976b3 c2976b3) {
        c2976b3.getClass();
        r10.zzh = c2976b3;
        r10.zzd |= 2;
    }

    static /* synthetic */ void I(R2 r10, B3 b10) {
        b10.getClass();
        r10.zzf = b10;
        r10.zze = 7;
    }

    static /* synthetic */ void J(R2 r10, R3 r11) {
        r11.getClass();
        r10.zzf = r11;
        r10.zze = 6;
    }

    static /* synthetic */ void K(R2 r10, int i10) {
        r10.zzg = i10 - 1;
        r10.zzd |= 1;
    }

    public static P2 L() {
        return (P2) zzb.p();
    }

    public final B3 F() {
        return this.zze == 7 ? (B3) this.zzf : B3.G();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", S2.f28879a, "zzh", C3070u3.class, "zzi", C2996f3.f29112a, R3.class, B3.class});
        }
        if (i11 == 3) {
            return new R2();
        }
        Q2 q10 = null;
        if (i11 == 4) {
            return new P2(q10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
