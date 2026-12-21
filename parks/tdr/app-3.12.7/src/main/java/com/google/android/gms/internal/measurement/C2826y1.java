package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2826y1 extends J3 implements InterfaceC2760o4 {
    private static final C2826y1 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private P3 zzk = J3.n();

    static {
        C2826y1 c2826y1 = new C2826y1();
        zza = c2826y1;
        J3.r(C2826y1.class, c2826y1);
    }

    private C2826y1() {
    }

    public static C2819x1 A() {
        return (C2819x1) zza.s();
    }

    static /* synthetic */ void F(C2826y1 c2826y1, String str) {
        str.getClass();
        c2826y1.zze |= 1;
        c2826y1.zzf = str;
    }

    static /* synthetic */ void G(C2826y1 c2826y1, String str) {
        str.getClass();
        c2826y1.zze |= 2;
        c2826y1.zzg = str;
    }

    static /* synthetic */ void H(C2826y1 c2826y1) {
        c2826y1.zze &= -3;
        c2826y1.zzg = zza.zzg;
    }

    static /* synthetic */ void I(C2826y1 c2826y1, long j10) {
        c2826y1.zze |= 4;
        c2826y1.zzh = j10;
    }

    static /* synthetic */ void J(C2826y1 c2826y1) {
        c2826y1.zze &= -5;
        c2826y1.zzh = 0L;
    }

    static /* synthetic */ void L(C2826y1 c2826y1, double d10) {
        c2826y1.zze |= 16;
        c2826y1.zzj = d10;
    }

    static /* synthetic */ void M(C2826y1 c2826y1) {
        c2826y1.zze &= -17;
        c2826y1.zzj = 0.0d;
    }

    static /* synthetic */ void N(C2826y1 c2826y1, C2826y1 c2826y2) {
        c2826y2.getClass();
        c2826y1.Y();
        c2826y1.zzk.add(c2826y2);
    }

    static /* synthetic */ void O(C2826y1 c2826y1, Iterable iterable) {
        c2826y1.Y();
        S2.c(iterable, c2826y1.zzk);
    }

    private final void Y() {
        P3 p10 = this.zzk;
        if (p10.c()) {
            return;
        }
        this.zzk = J3.o(p10);
    }

    public final String C() {
        return this.zzf;
    }

    public final String D() {
        return this.zzg;
    }

    public final List E() {
        return this.zzk;
    }

    public final boolean Q() {
        return (this.zze & 16) != 0;
    }

    public final boolean U() {
        return (this.zze & 8) != 0;
    }

    public final boolean V() {
        return (this.zze & 4) != 0;
    }

    public final boolean W() {
        return (this.zze & 1) != 0;
    }

    public final boolean X() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", C2826y1.class});
        }
        if (i11 == 3) {
            return new C2826y1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new C2819x1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final double w() {
        return this.zzj;
    }

    public final float x() {
        return this.zzi;
    }

    public final int y() {
        return this.zzk.size();
    }

    public final long z() {
        return this.zzh;
    }
}
