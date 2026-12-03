package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1306z3 extends D1 implements InterfaceC1211g2 {
    private static final C1306z3 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C1306z3 c1306z3 = new C1306z3();
        zzb = c1306z3;
        D1.A(C1306z3.class, c1306z3);
    }

    private C1306z3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C1301y3.a, "zzf"});
        }
        if (i2 == 3) {
            return new C1306z3();
        }
        A3 a3 = null;
        if (i2 == 4) {
            return new C1296x3(a3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
