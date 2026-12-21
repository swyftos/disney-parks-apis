package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3070u3 extends D1 implements InterfaceC3000g2 {
    private static final C3070u3 zzb;
    private int zzd;
    private int zze;

    static {
        C3070u3 c3070u3 = new C3070u3();
        zzb = c3070u3;
        D1.A(C3070u3.class, c3070u3);
    }

    private C3070u3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C3060s3.f29191a});
        }
        if (i11 == 3) {
            return new C3070u3();
        }
        C3065t3 c3065t3 = null;
        if (i11 == 4) {
            return new C3055r3(c3065t3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
