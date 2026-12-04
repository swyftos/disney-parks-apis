package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T1 extends J3 implements InterfaceC0971o4 {
    private static final T1 zza;
    private int zze;
    private String zzf = "";
    private P3 zzg = J3.n();

    static {
        T1 t1 = new T1();
        zza = t1;
        J3.r(T1.class, t1);
    }

    private T1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", C0859a2.class});
        }
        if (i2 == 3) {
            return new T1();
        }
        P1 p1 = null;
        if (i2 == 4) {
            return new S1(p1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String x() {
        return this.zzf;
    }

    public final List y() {
        return this.zzg;
    }
}
