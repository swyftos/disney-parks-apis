package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3021k3 extends D1 implements InterfaceC3000g2 {
    private static final C3021k3 zzb;
    private int zzd;
    private int zzf;
    private C2976b3 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private H1 zzg = D1.u();
    private I1 zzh = D1.v();

    static {
        C3021k3 c3021k3 = new C3021k3();
        zzb = c3021k3;
        D1.A(C3021k3.class, c3021k3);
    }

    private C3021k3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", C3011i3.f29144a, "zzg", C2996f3.f29112a, "zzh", H3.class, "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C3021k3();
        }
        C3016j3 c3016j3 = null;
        if (i11 == 4) {
            return new C3006h3(c3016j3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
