package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W2 extends D1 implements InterfaceC1211g2 {
    private static final W2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        W2 w2 = new W2();
        zzb = w2;
        D1.A(W2.class, w2);
    }

    private W2() {
    }

    static /* synthetic */ void F(W2 w2, EnumC1212g3 enumC1212g3) {
        w2.zzh = enumC1212g3.zza();
        w2.zzd |= 2;
    }

    static /* synthetic */ void G(W2 w2, B3 b3) {
        b3.getClass();
        w2.zzf = b3;
        w2.zze = 4;
    }

    static /* synthetic */ void H(W2 w2, R3 r3) {
        r3.getClass();
        w2.zzf = r3;
        w2.zze = 3;
    }

    static /* synthetic */ void I(W2 w2, int i) {
        w2.zzg = i - 1;
        w2.zzd |= 1;
    }

    public static T2 J() {
        return (T2) zzb.p();
    }

    public final B3 E() {
        return this.zze == 4 ? (B3) this.zzf : B3.G();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", S2.a, C1281u3.class, R3.class, B3.class, "zzh", C1207f3.a});
        }
        if (i2 == 3) {
            return new W2();
        }
        V2 v2 = null;
        if (i2 == 4) {
            return new T2(v2);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
