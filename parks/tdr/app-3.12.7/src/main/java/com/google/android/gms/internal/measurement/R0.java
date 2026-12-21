package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R0 extends J3 implements InterfaceC2760o4 {
    private static final R0 zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        R0 r10 = new R0();
        zza = r10;
        J3.r(R0.class, r10);
    }

    private R0() {
    }

    public static R0 x() {
        return zza;
    }

    public final String A() {
        return this.zzi;
    }

    public final boolean B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zze & 1) != 0;
    }

    public final boolean D() {
        return (this.zze & 4) != 0;
    }

    public final boolean E() {
        return (this.zze & 2) != 0;
    }

    public final boolean F() {
        return (this.zze & 16) != 0;
    }

    public final boolean G() {
        return (this.zze & 8) != 0;
    }

    public final int H() {
        int iA = Q0.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", P0.f27243a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new R0();
        }
        G0 g10 = null;
        if (i11 == 4) {
            return new N0(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final String y() {
        return this.zzh;
    }

    public final String z() {
        return this.zzj;
    }
}
