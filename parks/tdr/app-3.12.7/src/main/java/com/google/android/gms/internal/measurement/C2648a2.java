package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2648a2 extends J3 implements InterfaceC2760o4 {
    private static final C2648a2 zza;
    private int zze;
    private int zzf;
    private P3 zzg = J3.n();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        C2648a2 c2648a2 = new C2648a2();
        zza = c2648a2;
        J3.r(C2648a2.class, c2648a2);
    }

    private C2648a2() {
    }

    public final List A() {
        return this.zzg;
    }

    public final boolean B() {
        return this.zzj;
    }

    public final boolean C() {
        return (this.zze & 8) != 0;
    }

    public final boolean D() {
        return (this.zze & 16) != 0;
    }

    public final boolean E() {
        return (this.zze & 4) != 0;
    }

    public final int F() {
        int iA = Z1.a(this.zzf);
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
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", Y1.f27329a, "zzg", C2648a2.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C2648a2();
        }
        P1 p10 = null;
        if (i11 == 4) {
            return new W1(p10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final double w() {
        return this.zzk;
    }

    public final String y() {
        return this.zzh;
    }

    public final String z() {
        return this.zzi;
    }
}
