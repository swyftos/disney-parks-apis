package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1202e3 extends D1 implements InterfaceC1211g2 {
    private static final C1202e3 zzb;

    static {
        C1202e3 c1202e3 = new C1202e3();
        zzb = c1202e3;
        D1.A(C1202e3.class, c1202e3);
    }

    private C1202e3() {
    }

    public static C1202e3 F() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        C1197d3 c1197d3 = null;
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new C1202e3();
        }
        if (i2 == 4) {
            return new C1192c3(c1197d3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
