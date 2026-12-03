package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A1 extends J3 implements InterfaceC0971o4 {
    private static final A1 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private C0968o1 zzh;

    static {
        A1 a1 = new A1();
        zza = a1;
        J3.r(A1.class, a1);
    }

    private A1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new A1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new C1044z1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
