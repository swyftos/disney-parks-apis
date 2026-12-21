package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T0 extends J3 implements InterfaceC2760o4 {
    private static final T0 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private M0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        T0 t10 = new T0();
        zza = t10;
        J3.r(T0.class, t10);
    }

    private T0() {
    }

    static /* synthetic */ void B(T0 t10, String str) {
        t10.zze |= 2;
        t10.zzg = str;
    }

    public static S0 y() {
        return (S0) zza.s();
    }

    public final String A() {
        return this.zzg;
    }

    public final boolean C() {
        return this.zzi;
    }

    public final boolean D() {
        return this.zzj;
    }

    public final boolean E() {
        return this.zzk;
    }

    public final boolean F() {
        return (this.zze & 1) != 0;
    }

    public final boolean G() {
        return (this.zze & 32) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new T0();
        }
        G0 g10 = null;
        if (i11 == 4) {
            return new S0(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzf;
    }

    public final M0 x() {
        M0 m10 = this.zzh;
        return m10 == null ? M0.x() : m10;
    }
}
