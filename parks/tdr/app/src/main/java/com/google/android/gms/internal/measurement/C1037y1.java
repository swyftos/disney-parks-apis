package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1037y1 extends J3 implements InterfaceC0971o4 {
    private static final C1037y1 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private P3 zzk = J3.n();

    static {
        C1037y1 c1037y1 = new C1037y1();
        zza = c1037y1;
        J3.r(C1037y1.class, c1037y1);
    }

    private C1037y1() {
    }

    public static C1030x1 A() {
        return (C1030x1) zza.s();
    }

    static /* synthetic */ void F(C1037y1 c1037y1, String str) {
        str.getClass();
        c1037y1.zze |= 1;
        c1037y1.zzf = str;
    }

    static /* synthetic */ void G(C1037y1 c1037y1, String str) {
        str.getClass();
        c1037y1.zze |= 2;
        c1037y1.zzg = str;
    }

    static /* synthetic */ void H(C1037y1 c1037y1) {
        c1037y1.zze &= -3;
        c1037y1.zzg = zza.zzg;
    }

    static /* synthetic */ void I(C1037y1 c1037y1, long j) {
        c1037y1.zze |= 4;
        c1037y1.zzh = j;
    }

    static /* synthetic */ void J(C1037y1 c1037y1) {
        c1037y1.zze &= -5;
        c1037y1.zzh = 0L;
    }

    static /* synthetic */ void K(C1037y1 c1037y1, double d) {
        c1037y1.zze |= 16;
        c1037y1.zzj = d;
    }

    static /* synthetic */ void L(C1037y1 c1037y1) {
        c1037y1.zze &= -17;
        c1037y1.zzj = 0.0d;
    }

    static /* synthetic */ void M(C1037y1 c1037y1, C1037y1 c1037y2) {
        c1037y2.getClass();
        c1037y1.Y();
        c1037y1.zzk.add(c1037y2);
    }

    static /* synthetic */ void N(C1037y1 c1037y1, Iterable iterable) {
        c1037y1.Y();
        S2.c(iterable, c1037y1.zzk);
    }

    private final void Y() {
        P3 p3 = this.zzk;
        if (p3.c()) {
            return;
        }
        this.zzk = J3.o(p3);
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

    public final boolean S() {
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
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", C1037y1.class});
        }
        if (i2 == 3) {
            return new C1037y1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new C1030x1(c0946l1);
        }
        if (i2 != 5) {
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
