package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M1 extends J3 implements InterfaceC0971o4 {
    private static final M1 zza;
    private int zze;
    private int zzf;
    private O3 zzg = J3.l();

    static {
        M1 m1 = new M1();
        zza = m1;
        J3.r(M1.class, m1);
    }

    private M1() {
    }

    static /* synthetic */ void C(M1 m1, int i) {
        m1.zze |= 1;
        m1.zzf = i;
    }

    static /* synthetic */ void D(M1 m1, Iterable iterable) {
        O3 o3 = m1.zzg;
        if (!o3.c()) {
            m1.zzg = J3.m(o3);
        }
        S2.c(iterable, m1.zzg);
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
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new M1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new L1(c0946l1);
        }
        if (i2 != 5) {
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

    public final long y(int i) {
        return this.zzg.l(i);
    }
}
