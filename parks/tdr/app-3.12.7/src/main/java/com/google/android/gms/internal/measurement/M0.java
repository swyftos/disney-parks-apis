package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M0 extends J3 implements InterfaceC2760o4 {
    private static final M0 zza;
    private int zze;
    private Y0 zzf;
    private R0 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        M0 m10 = new M0();
        zza = m10;
        J3.r(M0.class, m10);
    }

    private M0() {
    }

    static /* synthetic */ void B(M0 m10, String str) {
        m10.zze |= 8;
        m10.zzi = str;
    }

    public static M0 x() {
        return zza;
    }

    public final String A() {
        return this.zzi;
    }

    public final boolean C() {
        return this.zzh;
    }

    public final boolean D() {
        return (this.zze & 4) != 0;
    }

    public final boolean E() {
        return (this.zze & 2) != 0;
    }

    public final boolean F() {
        return (this.zze & 8) != 0;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new M0();
        }
        G0 g10 = null;
        if (i11 == 4) {
            return new L0(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final R0 y() {
        R0 r10 = this.zzg;
        return r10 == null ? R0.x() : r10;
    }

    public final Y0 z() {
        Y0 y10 = this.zzf;
        return y10 == null ? Y0.y() : y10;
    }
}
