package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K1 extends J3 implements InterfaceC2760o4 {
    private static final K1 zza;
    private O3 zze = J3.l();
    private O3 zzf = J3.l();
    private P3 zzg = J3.n();
    private P3 zzh = J3.n();

    static {
        K1 k10 = new K1();
        zza = k10;
        J3.r(K1.class, k10);
    }

    private K1() {
    }

    public static J1 B() {
        return (J1) zza.s();
    }

    public static K1 D() {
        return zza;
    }

    static /* synthetic */ void J(K1 k10, Iterable iterable) {
        O3 o10 = k10.zze;
        if (!o10.c()) {
            k10.zze = J3.m(o10);
        }
        S2.c(iterable, k10.zze);
    }

    static /* synthetic */ void M(K1 k10, Iterable iterable) {
        O3 o10 = k10.zzf;
        if (!o10.c()) {
            k10.zzf = J3.m(o10);
        }
        S2.c(iterable, k10.zzf);
    }

    static /* synthetic */ void O(K1 k10, Iterable iterable) {
        k10.X();
        S2.c(iterable, k10.zzg);
    }

    static /* synthetic */ void Q(K1 k10, int i10) {
        k10.X();
        k10.zzg.remove(i10);
    }

    static /* synthetic */ void U(K1 k10, Iterable iterable) {
        k10.Y();
        S2.c(iterable, k10.zzh);
    }

    static /* synthetic */ void W(K1 k10, int i10) {
        k10.Y();
        k10.zzh.remove(i10);
    }

    private final void X() {
        P3 p10 = this.zzg;
        if (p10.c()) {
            return;
        }
        this.zzg = J3.o(p10);
    }

    private final void Y() {
        P3 p10 = this.zzh;
        if (p10.c()) {
            return;
        }
        this.zzh = J3.o(p10);
    }

    public final C2784s1 A(int i10) {
        return (C2784s1) this.zzg.get(i10);
    }

    public final M1 E(int i10) {
        return (M1) this.zzh.get(i10);
    }

    public final List F() {
        return this.zzg;
    }

    public final List G() {
        return this.zzf;
    }

    public final List H() {
        return this.zzh;
    }

    public final List I() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", C2784s1.class, "zzh", M1.class});
        }
        if (i11 == 3) {
            return new K1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new J1(c2735l1);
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
        return this.zzf.size();
    }

    public final int y() {
        return this.zzh.size();
    }

    public final int z() {
        return this.zze.size();
    }
}
