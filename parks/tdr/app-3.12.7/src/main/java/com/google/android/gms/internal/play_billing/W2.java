package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W2 extends D1 implements InterfaceC3000g2 {
    private static final W2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        W2 w10 = new W2();
        zzb = w10;
        D1.A(W2.class, w10);
    }

    private W2() {
    }

    static /* synthetic */ void F(W2 w10, EnumC3001g3 enumC3001g3) {
        w10.zzh = enumC3001g3.zza();
        w10.zzd |= 2;
    }

    static /* synthetic */ void G(W2 w10, B3 b10) {
        b10.getClass();
        w10.zzf = b10;
        w10.zze = 4;
    }

    static /* synthetic */ void H(W2 w10, R3 r10) {
        r10.getClass();
        w10.zzf = r10;
        w10.zze = 3;
    }

    static /* synthetic */ void I(W2 w10, int i10) {
        w10.zzg = i10 - 1;
        w10.zzd |= 1;
    }

    public static T2 J() {
        return (T2) zzb.p();
    }

    public final B3 E() {
        return this.zze == 4 ? (B3) this.zzf : B3.G();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", S2.f28879a, C3070u3.class, R3.class, B3.class, "zzh", C2996f3.f29112a});
        }
        if (i11 == 3) {
            return new W2();
        }
        V2 v10 = null;
        if (i11 == 4) {
            return new T2(v10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
