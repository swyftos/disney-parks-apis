package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O1 extends J3 implements InterfaceC0971o4 {
    private static final O1 zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        O1 o1 = new O1();
        zza = o1;
        J3.r(O1.class, o1);
    }

    private O1() {
    }

    static /* synthetic */ void D(O1 o1, long j) {
        o1.zze |= 1;
        o1.zzf = j;
    }

    static /* synthetic */ void E(O1 o1, String str) {
        str.getClass();
        o1.zze |= 2;
        o1.zzg = str;
    }

    static /* synthetic */ void F(O1 o1, String str) {
        str.getClass();
        o1.zze |= 4;
        o1.zzh = str;
    }

    static /* synthetic */ void G(O1 o1) {
        o1.zze &= -5;
        o1.zzh = zza.zzh;
    }

    static /* synthetic */ void H(O1 o1, long j) {
        o1.zze |= 8;
        o1.zzi = j;
    }

    static /* synthetic */ void I(O1 o1) {
        o1.zze &= -9;
        o1.zzi = 0L;
    }

    static /* synthetic */ void J(O1 o1, double d) {
        o1.zze |= 32;
        o1.zzk = d;
    }

    static /* synthetic */ void K(O1 o1) {
        o1.zze &= -33;
        o1.zzk = 0.0d;
    }

    public static N1 z() {
        return (N1) zza.s();
    }

    public final String B() {
        return this.zzg;
    }

    public final String C() {
        return this.zzh;
    }

    public final boolean L() {
        return (this.zze & 32) != 0;
    }

    public final boolean M() {
        return (this.zze & 8) != 0;
    }

    public final boolean N() {
        return (this.zze & 1) != 0;
    }

    public final boolean O() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new O1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new N1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double w() {
        return this.zzk;
    }

    public final long x() {
        return this.zzi;
    }

    public final long y() {
        return this.zzf;
    }
}
