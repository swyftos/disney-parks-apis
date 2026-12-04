package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1262q3 extends D1 implements InterfaceC1211g2 {
    private static final C1262q3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C1262q3 c1262q3 = new C1262q3();
        zzb = c1262q3;
        D1.A(C1262q3.class, c1262q3);
    }

    private C1262q3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C1262q3();
        }
        C1257p3 c1257p3 = null;
        if (i2 == 4) {
            return new C1252o3(c1257p3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
