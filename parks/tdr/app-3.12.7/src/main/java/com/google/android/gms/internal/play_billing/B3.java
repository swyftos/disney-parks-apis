package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B3 extends D1 implements InterfaceC3000g2 {
    private static final B3 zzb;
    private int zzd;
    private I1 zze = D1.v();
    private String zzf = "";
    private boolean zzg;

    static {
        B3 b10 = new B3();
        zzb = b10;
        D1.A(B3.class, b10);
    }

    private B3() {
    }

    static /* synthetic */ void E(B3 b10, boolean z10) {
        b10.zzd |= 2;
        b10.zzg = z10;
    }

    public static B3 G() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C3095z3.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new B3();
        }
        A3 a10 = null;
        if (i11 == 4) {
            return new C3080w3(a10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
