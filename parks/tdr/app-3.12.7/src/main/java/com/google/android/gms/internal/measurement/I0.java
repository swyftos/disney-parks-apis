package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I0 extends J3 implements InterfaceC2760o4 {
    private static final I0 zza;
    private int zze;
    private int zzf;
    private P3 zzg = J3.n();
    private P3 zzh = J3.n();
    private boolean zzi;
    private boolean zzj;

    static {
        I0 i10 = new I0();
        zza = i10;
        J3.r(I0.class, i10);
    }

    private I0() {
    }

    static /* synthetic */ void E(I0 i10, int i11, T0 t10) {
        t10.getClass();
        P3 p10 = i10.zzg;
        if (!p10.c()) {
            i10.zzg = J3.o(p10);
        }
        i10.zzg.set(i11, t10);
    }

    static /* synthetic */ void F(I0 i10, int i11, K0 k10) {
        k10.getClass();
        P3 p10 = i10.zzh;
        if (!p10.c()) {
            i10.zzh = J3.o(p10);
        }
        i10.zzh.set(i11, k10);
    }

    public final K0 A(int i10) {
        return (K0) this.zzh.get(i10);
    }

    public final T0 B(int i10) {
        return (T0) this.zzg.get(i10);
    }

    public final List C() {
        return this.zzh;
    }

    public final List D() {
        return this.zzg;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", T0.class, "zzh", K0.class, "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new I0();
        }
        G0 g10 = null;
        if (i11 == 4) {
            return new H0(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzf;
    }

    public final int x() {
        return this.zzh.size();
    }

    public final int y() {
        return this.zzg.size();
    }
}
