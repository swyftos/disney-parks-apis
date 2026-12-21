package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Y0 extends J3 implements InterfaceC2760o4 {
    private static final Y0 zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private P3 zzi = J3.n();

    static {
        Y0 y10 = new Y0();
        zza = y10;
        J3.r(Y0.class, y10);
    }

    private Y0() {
    }

    public static Y0 y() {
        return zza;
    }

    public final List A() {
        return this.zzi;
    }

    public final boolean B() {
        return this.zzh;
    }

    public final boolean C() {
        return (this.zze & 4) != 0;
    }

    public final boolean D() {
        return (this.zze & 2) != 0;
    }

    public final boolean E() {
        return (this.zze & 1) != 0;
    }

    public final int F() {
        int iA = X0.a(this.zzf);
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
            return J3.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", W0.f27305a, "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new Y0();
        }
        G0 g10 = null;
        if (i11 == 4) {
            return new U0(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzi.size();
    }

    public final String z() {
        return this.zzg;
    }
}
