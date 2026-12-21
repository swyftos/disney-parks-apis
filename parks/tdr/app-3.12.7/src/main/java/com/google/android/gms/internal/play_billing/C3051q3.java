package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3051q3 extends D1 implements InterfaceC3000g2 {
    private static final C3051q3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C3051q3 c3051q3 = new C3051q3();
        zzb = c3051q3;
        D1.A(C3051q3.class, c3051q3);
    }

    private C3051q3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C3051q3();
        }
        C3046p3 c3046p3 = null;
        if (i11 == 4) {
            return new C3041o3(c3046p3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
