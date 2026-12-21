package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2798u1 extends J3 implements InterfaceC2760o4 {
    private static final C2798u1 zza;
    private int zze;
    private P3 zzf = J3.n();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        C2798u1 c2798u1 = new C2798u1();
        zza = c2798u1;
        J3.r(C2798u1.class, c2798u1);
    }

    private C2798u1() {
    }

    public static C2791t1 A() {
        return (C2791t1) zza.s();
    }

    static /* synthetic */ void F(C2798u1 c2798u1, int i10, C2826y1 c2826y1) {
        c2826y1.getClass();
        c2798u1.U();
        c2798u1.zzf.set(i10, c2826y1);
    }

    static /* synthetic */ void G(C2798u1 c2798u1, C2826y1 c2826y1) {
        c2826y1.getClass();
        c2798u1.U();
        c2798u1.zzf.add(c2826y1);
    }

    static /* synthetic */ void H(C2798u1 c2798u1, Iterable iterable) {
        c2798u1.U();
        S2.c(iterable, c2798u1.zzf);
    }

    static /* synthetic */ void J(C2798u1 c2798u1, int i10) {
        c2798u1.U();
        c2798u1.zzf.remove(i10);
    }

    static /* synthetic */ void L(C2798u1 c2798u1, String str) {
        str.getClass();
        c2798u1.zze |= 1;
        c2798u1.zzg = str;
    }

    static /* synthetic */ void M(C2798u1 c2798u1, long j10) {
        c2798u1.zze |= 2;
        c2798u1.zzh = j10;
    }

    static /* synthetic */ void N(C2798u1 c2798u1, long j10) {
        c2798u1.zze |= 4;
        c2798u1.zzi = j10;
    }

    private final void U() {
        P3 p10 = this.zzf;
        if (p10.c()) {
            return;
        }
        this.zzf = J3.o(p10);
    }

    public final C2826y1 C(int i10) {
        return (C2826y1) this.zzf.get(i10);
    }

    public final String D() {
        return this.zzg;
    }

    public final List E() {
        return this.zzf;
    }

    public final boolean O() {
        return (this.zze & 8) != 0;
    }

    public final boolean P() {
        return (this.zze & 4) != 0;
    }

    public final boolean Q() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", C2826y1.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C2798u1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new C2791t1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzj;
    }

    public final int x() {
        return this.zzf.size();
    }

    public final long y() {
        return this.zzi;
    }

    public final long z() {
        return this.zzh;
    }
}
