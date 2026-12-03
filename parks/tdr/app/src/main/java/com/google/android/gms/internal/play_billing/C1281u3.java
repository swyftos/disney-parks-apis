package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1281u3 extends D1 implements InterfaceC1211g2 {
    private static final C1281u3 zzb;
    private int zzd;
    private int zze;

    static {
        C1281u3 c1281u3 = new C1281u3();
        zzb = c1281u3;
        D1.A(C1281u3.class, c1281u3);
    }

    private C1281u3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C1271s3.a});
        }
        if (i2 == 3) {
            return new C1281u3();
        }
        C1276t3 c1276t3 = null;
        if (i2 == 4) {
            return new C1266r3(c1276t3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
