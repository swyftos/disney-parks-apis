package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R1 extends J3 implements InterfaceC0971o4 {
    private static final R1 zza;
    private P3 zze = J3.n();

    static {
        R1 r1 = new R1();
        zza = r1;
        J3.r(R1.class, r1);
    }

    private R1() {
    }

    public static R1 y() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", T1.class});
        }
        if (i2 == 3) {
            return new R1();
        }
        P1 p1 = null;
        if (i2 == 4) {
            return new Q1(p1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zze.size();
    }

    public final List z() {
        return this.zze;
    }
}
