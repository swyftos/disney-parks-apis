package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K3 extends D1 implements InterfaceC3000g2 {
    private static final K3 zzb;
    private int zzd;
    private C2976b3 zze;
    private long zzf;

    static {
        K3 k10 = new K3();
        zzb = k10;
        D1.A(K3.class, k10);
    }

    private K3() {
    }

    static /* synthetic */ void E(K3 k10, C2976b3 c2976b3) {
        c2976b3.getClass();
        k10.zze = c2976b3;
        k10.zzd |= 1;
    }

    static /* synthetic */ void F(K3 k10, long j10) {
        k10.zzd |= 2;
        k10.zzf = j10;
    }

    public static I3 G() {
        return (I3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new K3();
        }
        J3 j10 = null;
        if (i11 == 4) {
            return new I3(j10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
