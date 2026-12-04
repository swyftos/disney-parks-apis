package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I0 extends J3 implements InterfaceC0971o4 {
    private static final I0 zza;
    private int zze;
    private int zzf;
    private P3 zzg = J3.n();
    private P3 zzh = J3.n();
    private boolean zzi;
    private boolean zzj;

    static {
        I0 i0 = new I0();
        zza = i0;
        J3.r(I0.class, i0);
    }

    private I0() {
    }

    static /* synthetic */ void E(I0 i0, int i, T0 t0) {
        t0.getClass();
        P3 p3 = i0.zzg;
        if (!p3.c()) {
            i0.zzg = J3.o(p3);
        }
        i0.zzg.set(i, t0);
    }

    static /* synthetic */ void F(I0 i0, int i, K0 k0) {
        k0.getClass();
        P3 p3 = i0.zzh;
        if (!p3.c()) {
            i0.zzh = J3.o(p3);
        }
        i0.zzh.set(i, k0);
    }

    public final K0 A(int i) {
        return (K0) this.zzh.get(i);
    }

    public final T0 B(int i) {
        return (T0) this.zzg.get(i);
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
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", T0.class, "zzh", K0.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new I0();
        }
        G0 g0 = null;
        if (i2 == 4) {
            return new H0(g0);
        }
        if (i2 != 5) {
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
