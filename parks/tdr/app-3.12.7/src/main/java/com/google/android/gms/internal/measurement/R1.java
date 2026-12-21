package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R1 extends J3 implements InterfaceC2760o4 {
    private static final R1 zza;
    private P3 zze = J3.n();

    static {
        R1 r10 = new R1();
        zza = r10;
        J3.r(R1.class, r10);
    }

    private R1() {
    }

    public static R1 y() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", T1.class});
        }
        if (i11 == 3) {
            return new R1();
        }
        P1 p10 = null;
        if (i11 == 4) {
            return new Q1(p10);
        }
        if (i11 != 5) {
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
