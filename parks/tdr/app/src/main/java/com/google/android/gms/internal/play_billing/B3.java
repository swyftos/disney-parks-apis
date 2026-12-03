package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B3 extends D1 implements InterfaceC1211g2 {
    private static final B3 zzb;
    private int zzd;
    private I1 zze = D1.v();
    private String zzf = "";
    private boolean zzg;

    static {
        B3 b3 = new B3();
        zzb = b3;
        D1.A(B3.class, b3);
    }

    private B3() {
    }

    static /* synthetic */ void E(B3 b3, boolean z) {
        b3.zzd |= 2;
        b3.zzg = z;
    }

    public static B3 G() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C1306z3.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new B3();
        }
        A3 a3 = null;
        if (i2 == 4) {
            return new C1291w3(a3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
