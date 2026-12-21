package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T1 extends J3 implements InterfaceC2760o4 {
    private static final T1 zza;
    private int zze;
    private String zzf = "";
    private P3 zzg = J3.n();

    static {
        T1 t10 = new T1();
        zza = t10;
        J3.r(T1.class, t10);
    }

    private T1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", C2648a2.class});
        }
        if (i11 == 3) {
            return new T1();
        }
        P1 p10 = null;
        if (i11 == 4) {
            return new S1(p10);
        }
        if (i11 != 5) {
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
