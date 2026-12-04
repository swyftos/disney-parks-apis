package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0874c1 extends J3 implements InterfaceC0971o4 {
    private static final C0874c1 zza;
    private int zze;
    private String zzf = "";
    private P3 zzg = J3.n();
    private boolean zzh;

    static {
        C0874c1 c0874c1 = new C0874c1();
        zza = c0874c1;
        J3.r(C0874c1.class, c0874c1);
    }

    private C0874c1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", C0922i1.class, "zzh"});
        }
        if (i2 == 3) {
            return new C0874c1();
        }
        Z0 z0 = null;
        if (i2 == 4) {
            return new C0858a1(z0);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String x() {
        return this.zzf;
    }
}
