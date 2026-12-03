package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0859a2 extends J3 implements InterfaceC0971o4 {
    private static final C0859a2 zza;
    private int zze;
    private int zzf;
    private P3 zzg = J3.n();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        C0859a2 c0859a2 = new C0859a2();
        zza = c0859a2;
        J3.r(C0859a2.class, c0859a2);
    }

    private C0859a2() {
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
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", Y1.a, "zzg", C0859a2.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C0859a2();
        }
        P1 p1 = null;
        if (i2 == 4) {
            return new W1(p1);
        }
        if (i2 != 5) {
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
