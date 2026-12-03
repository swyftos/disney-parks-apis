package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D1 extends J3 implements InterfaceC0971o4 {
    private static final D1 zza;
    private P3 zze = J3.n();

    static {
        D1 d1 = new D1();
        zza = d1;
        J3.r(D1.class, d1);
    }

    private D1() {
    }

    static /* synthetic */ void A(D1 d1, F1 f1) {
        f1.getClass();
        P3 p3 = d1.zze;
        if (!p3.c()) {
            d1.zze = J3.o(p3);
        }
        d1.zze.add(f1);
    }

    public static B1 w() {
        return (B1) zza.s();
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", F1.class});
        }
        if (i2 == 3) {
            return new D1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new B1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final F1 y(int i) {
        return (F1) this.zze.get(0);
    }

    public final List z() {
        return this.zze;
    }
}
