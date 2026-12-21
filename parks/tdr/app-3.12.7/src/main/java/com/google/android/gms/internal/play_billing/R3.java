package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R3 extends D1 implements InterfaceC3000g2 {
    private static final R3 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        R3 r10 = new R3();
        zzb = r10;
        D1.A(R3.class, r10);
    }

    private R3() {
    }

    static /* synthetic */ void E(R3 r10, boolean z10) {
        r10.zzd |= 8;
        r10.zzh = z10;
    }

    static /* synthetic */ void F(R3 r10, int i10) {
        r10.zzd |= 16;
        r10.zzi = i10;
    }

    static /* synthetic */ void G(R3 r10, long j10) {
        r10.zzd |= 4;
        r10.zzg = j10;
    }

    static /* synthetic */ void H(R3 r10, boolean z10) {
        r10.zzd |= 2;
        r10.zzf = true;
    }

    public static P3 I() {
        return (P3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new R3();
        }
        Q3 q10 = null;
        if (i11 == 4) {
            return new P3(q10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
