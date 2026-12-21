package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M1 extends J3 implements InterfaceC2760o4 {
    private static final M1 zza;
    private int zze;
    private int zzf;
    private O3 zzg = J3.l();

    static {
        M1 m10 = new M1();
        zza = m10;
        J3.r(M1.class, m10);
    }

    private M1() {
    }

    static /* synthetic */ void C(M1 m10, int i10) {
        m10.zze |= 1;
        m10.zzf = i10;
    }

    static /* synthetic */ void D(M1 m10, Iterable iterable) {
        O3 o10 = m10.zzg;
        if (!o10.c()) {
            m10.zzg = J3.m(o10);
        }
        S2.c(iterable, m10.zzg);
    }

    public static L1 z() {
        return (L1) zza.s();
    }

    public final List B() {
        return this.zzg;
    }

    public final boolean E() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new M1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new L1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzg.size();
    }

    public final int x() {
        return this.zzf;
    }

    public final long y(int i10) {
        return this.zzg.l(i10);
    }
}
