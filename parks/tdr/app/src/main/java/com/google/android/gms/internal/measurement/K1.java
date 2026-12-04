package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K1 extends J3 implements InterfaceC0971o4 {
    private static final K1 zza;
    private O3 zze = J3.l();
    private O3 zzf = J3.l();
    private P3 zzg = J3.n();
    private P3 zzh = J3.n();

    static {
        K1 k1 = new K1();
        zza = k1;
        J3.r(K1.class, k1);
    }

    private K1() {
    }

    public static J1 B() {
        return (J1) zza.s();
    }

    public static K1 D() {
        return zza;
    }

    static /* synthetic */ void J(K1 k1, Iterable iterable) {
        O3 o3 = k1.zze;
        if (!o3.c()) {
            k1.zze = J3.m(o3);
        }
        S2.c(iterable, k1.zze);
    }

    static /* synthetic */ void L(K1 k1, Iterable iterable) {
        O3 o3 = k1.zzf;
        if (!o3.c()) {
            k1.zzf = J3.m(o3);
        }
        S2.c(iterable, k1.zzf);
    }

    static /* synthetic */ void N(K1 k1, Iterable iterable) {
        k1.X();
        S2.c(iterable, k1.zzg);
    }

    static /* synthetic */ void S(K1 k1, int i) {
        k1.X();
        k1.zzg.remove(i);
    }

    static /* synthetic */ void U(K1 k1, Iterable iterable) {
        k1.Y();
        S2.c(iterable, k1.zzh);
    }

    static /* synthetic */ void W(K1 k1, int i) {
        k1.Y();
        k1.zzh.remove(i);
    }

    private final void X() {
        P3 p3 = this.zzg;
        if (p3.c()) {
            return;
        }
        this.zzg = J3.o(p3);
    }

    private final void Y() {
        P3 p3 = this.zzh;
        if (p3.c()) {
            return;
        }
        this.zzh = J3.o(p3);
    }

    public final C0995s1 A(int i) {
        return (C0995s1) this.zzg.get(i);
    }

    public final M1 E(int i) {
        return (M1) this.zzh.get(i);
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
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", C0995s1.class, "zzh", M1.class});
        }
        if (i2 == 3) {
            return new K1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new J1(c0946l1);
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
        return this.zzf.size();
    }

    public final int y() {
        return this.zzh.size();
    }

    public final int z() {
        return this.zze.size();
    }
}
