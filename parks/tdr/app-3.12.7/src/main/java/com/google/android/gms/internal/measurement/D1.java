package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D1 extends J3 implements InterfaceC2760o4 {
    private static final D1 zza;
    private P3 zze = J3.n();

    static {
        D1 d10 = new D1();
        zza = d10;
        J3.r(D1.class, d10);
    }

    private D1() {
    }

    static /* synthetic */ void A(D1 d10, F1 f10) {
        f10.getClass();
        P3 p10 = d10.zze;
        if (!p10.c()) {
            d10.zze = J3.o(p10);
        }
        d10.zze.add(f10);
    }

    public static B1 w() {
        return (B1) zza.s();
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", F1.class});
        }
        if (i11 == 3) {
            return new D1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new B1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final F1 y(int i10) {
        return (F1) this.zze.get(0);
    }

    public final List z() {
        return this.zze;
    }
}
