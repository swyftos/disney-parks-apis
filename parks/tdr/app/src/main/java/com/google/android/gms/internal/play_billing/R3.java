package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R3 extends D1 implements InterfaceC1211g2 {
    private static final R3 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        R3 r3 = new R3();
        zzb = r3;
        D1.A(R3.class, r3);
    }

    private R3() {
    }

    static /* synthetic */ void E(R3 r3, boolean z) {
        r3.zzd |= 8;
        r3.zzh = z;
    }

    static /* synthetic */ void F(R3 r3, int i) {
        r3.zzd |= 16;
        r3.zzi = i;
    }

    static /* synthetic */ void G(R3 r3, long j) {
        r3.zzd |= 4;
        r3.zzg = j;
    }

    static /* synthetic */ void H(R3 r3, boolean z) {
        r3.zzd |= 2;
        r3.zzf = true;
    }

    public static P3 I() {
        return (P3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new R3();
        }
        Q3 q3 = null;
        if (i2 == 4) {
            return new P3(q3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
