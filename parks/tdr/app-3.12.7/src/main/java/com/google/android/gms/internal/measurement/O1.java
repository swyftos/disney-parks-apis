package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O1 extends J3 implements InterfaceC2760o4 {
    private static final O1 zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        O1 o10 = new O1();
        zza = o10;
        J3.r(O1.class, o10);
    }

    private O1() {
    }

    static /* synthetic */ void D(O1 o10, long j10) {
        o10.zze |= 1;
        o10.zzf = j10;
    }

    static /* synthetic */ void E(O1 o10, String str) {
        str.getClass();
        o10.zze |= 2;
        o10.zzg = str;
    }

    static /* synthetic */ void F(O1 o10, String str) {
        str.getClass();
        o10.zze |= 4;
        o10.zzh = str;
    }

    static /* synthetic */ void G(O1 o10) {
        o10.zze &= -5;
        o10.zzh = zza.zzh;
    }

    static /* synthetic */ void H(O1 o10, long j10) {
        o10.zze |= 8;
        o10.zzi = j10;
    }

    static /* synthetic */ void I(O1 o10) {
        o10.zze &= -9;
        o10.zzi = 0L;
    }

    static /* synthetic */ void J(O1 o10, double d10) {
        o10.zze |= 32;
        o10.zzk = d10;
    }

    static /* synthetic */ void L(O1 o10) {
        o10.zze &= -33;
        o10.zzk = 0.0d;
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

    public final boolean M() {
        return (this.zze & 32) != 0;
    }

    public final boolean N() {
        return (this.zze & 8) != 0;
    }

    public final boolean O() {
        return (this.zze & 1) != 0;
    }

    public final boolean P() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new O1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new N1(c2735l1);
        }
        if (i11 != 5) {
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
