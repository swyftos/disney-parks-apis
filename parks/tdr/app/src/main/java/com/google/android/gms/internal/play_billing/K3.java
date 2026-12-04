package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K3 extends D1 implements InterfaceC1211g2 {
    private static final K3 zzb;
    private int zzd;
    private C1187b3 zze;
    private long zzf;

    static {
        K3 k3 = new K3();
        zzb = k3;
        D1.A(K3.class, k3);
    }

    private K3() {
    }

    static /* synthetic */ void E(K3 k3, C1187b3 c1187b3) {
        c1187b3.getClass();
        k3.zze = c1187b3;
        k3.zzd |= 1;
    }

    static /* synthetic */ void F(K3 k3, long j) {
        k3.zzd |= 2;
        k3.zzf = j;
    }

    public static I3 G() {
        return (I3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new K3();
        }
        J3 j3 = null;
        if (i2 == 4) {
            return new I3(j3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
