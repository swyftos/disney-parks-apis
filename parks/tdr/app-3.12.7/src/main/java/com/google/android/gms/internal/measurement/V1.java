package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V1 extends J3 implements InterfaceC2760o4 {
    private static final V1 zza;
    private int zze;
    private P3 zzf = J3.n();
    private R1 zzg;

    static {
        V1 v10 = new V1();
        zza = v10;
        J3.r(V1.class, v10);
    }

    private V1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", C2648a2.class, "zzg"});
        }
        if (i11 == 3) {
            return new V1();
        }
        P1 p10 = null;
        if (i11 == 4) {
            return new U1(p10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final R1 w() {
        R1 r10 = this.zzg;
        return r10 == null ? R1.y() : r10;
    }

    public final List y() {
        return this.zzf;
    }
}
