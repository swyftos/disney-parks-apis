package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0938k1 extends J3 implements InterfaceC0971o4 {
    private static final C0938k1 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        C0938k1 c0938k1 = new C0938k1();
        zza = c0938k1;
        J3.r(C0938k1.class, c0938k1);
    }

    private C0938k1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C0938k1();
        }
        Z0 z0 = null;
        if (i2 == 4) {
            return new C0930j1(z0);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String x() {
        return this.zzf;
    }

    public final String y() {
        return this.zzg;
    }
}
