package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V1 extends J3 implements InterfaceC0971o4 {
    private static final V1 zza;
    private int zze;
    private P3 zzf = J3.n();
    private R1 zzg;

    static {
        V1 v1 = new V1();
        zza = v1;
        J3.r(V1.class, v1);
    }

    private V1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", C0859a2.class, "zzg"});
        }
        if (i2 == 3) {
            return new V1();
        }
        P1 p1 = null;
        if (i2 == 4) {
            return new U1(p1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final R1 w() {
        R1 r1 = this.zzg;
        return r1 == null ? R1.y() : r1;
    }

    public final List y() {
        return this.zzf;
    }
}
