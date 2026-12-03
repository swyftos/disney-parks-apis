package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1009u1 extends J3 implements InterfaceC0971o4 {
    private static final C1009u1 zza;
    private int zze;
    private P3 zzf = J3.n();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        C1009u1 c1009u1 = new C1009u1();
        zza = c1009u1;
        J3.r(C1009u1.class, c1009u1);
    }

    private C1009u1() {
    }

    public static C1002t1 A() {
        return (C1002t1) zza.s();
    }

    static /* synthetic */ void F(C1009u1 c1009u1, int i, C1037y1 c1037y1) {
        c1037y1.getClass();
        c1009u1.U();
        c1009u1.zzf.set(i, c1037y1);
    }

    static /* synthetic */ void G(C1009u1 c1009u1, C1037y1 c1037y1) {
        c1037y1.getClass();
        c1009u1.U();
        c1009u1.zzf.add(c1037y1);
    }

    static /* synthetic */ void H(C1009u1 c1009u1, Iterable iterable) {
        c1009u1.U();
        S2.c(iterable, c1009u1.zzf);
    }

    static /* synthetic */ void J(C1009u1 c1009u1, int i) {
        c1009u1.U();
        c1009u1.zzf.remove(i);
    }

    static /* synthetic */ void K(C1009u1 c1009u1, String str) {
        str.getClass();
        c1009u1.zze |= 1;
        c1009u1.zzg = str;
    }

    static /* synthetic */ void L(C1009u1 c1009u1, long j) {
        c1009u1.zze |= 2;
        c1009u1.zzh = j;
    }

    static /* synthetic */ void M(C1009u1 c1009u1, long j) {
        c1009u1.zze |= 4;
        c1009u1.zzi = j;
    }

    private final void U() {
        P3 p3 = this.zzf;
        if (p3.c()) {
            return;
        }
        this.zzf = J3.o(p3);
    }

    public final C1037y1 C(int i) {
        return (C1037y1) this.zzf.get(i);
    }

    public final String D() {
        return this.zzg;
    }

    public final List E() {
        return this.zzf;
    }

    public final boolean N() {
        return (this.zze & 8) != 0;
    }

    public final boolean O() {
        return (this.zze & 4) != 0;
    }

    public final boolean S() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", C1037y1.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new C1009u1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new C1002t1(c0946l1);
        }
        if (i2 != 5) {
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
