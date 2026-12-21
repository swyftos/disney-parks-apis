package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K0 extends J3 implements InterfaceC2760o4 {
    private static final K0 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private P3 zzh = J3.n();
    private boolean zzi;
    private R0 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        K0 k10 = new K0();
        zza = k10;
        J3.r(K0.class, k10);
    }

    private K0() {
    }

    static /* synthetic */ void E(K0 k10, String str) {
        k10.zze |= 2;
        k10.zzg = str;
    }

    static /* synthetic */ void F(K0 k10, int i10, M0 m10) {
        m10.getClass();
        P3 p10 = k10.zzh;
        if (!p10.c()) {
            k10.zzh = J3.o(p10);
        }
        k10.zzh.set(i10, m10);
    }

    public static J0 y() {
        return (J0) zza.s();
    }

    public final M0 A(int i10) {
        return (M0) this.zzh.get(i10);
    }

    public final R0 B() {
        R0 r10 = this.zzj;
        return r10 == null ? R0.x() : r10;
    }

    public final String C() {
        return this.zzg;
    }

    public final List D() {
        return this.zzh;
    }

    public final boolean G() {
        return this.zzk;
    }

    public final boolean H() {
        return this.zzl;
    }

    public final boolean I() {
        return this.zzm;
    }

    public final boolean J() {
        return (this.zze & 8) != 0;
    }

    public final boolean L() {
        return (this.zze & 1) != 0;
    }

    public final boolean M() {
        return (this.zze & 64) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", M0.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new K0();
        }
        G0 g10 = null;
        if (i11 == 4) {
            return new J0(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzh.size();
    }

    public final int x() {
        return this.zzf;
    }
}
