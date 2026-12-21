package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2976b3 extends D1 implements InterfaceC3000g2 {
    private static final C2976b3 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        C2976b3 c2976b3 = new C2976b3();
        zzb = c2976b3;
        D1.A(C2976b3.class, c2976b3);
    }

    private C2976b3() {
    }

    static /* synthetic */ void E(C2976b3 c2976b3, String str) {
        c2976b3.zzd |= 8;
        c2976b3.zzh = str;
    }

    static /* synthetic */ void F(C2976b3 c2976b3, String str) {
        str.getClass();
        c2976b3.zzd |= 2;
        c2976b3.zzf = str;
    }

    static /* synthetic */ void G(C2976b3 c2976b3, int i10) {
        c2976b3.zzd |= 16;
        c2976b3.zzi = i10;
    }

    static /* synthetic */ void H(C2976b3 c2976b3, Z2 z10) {
        c2976b3.zzg = z10.zza();
        c2976b3.zzd |= 4;
    }

    static /* synthetic */ void I(C2976b3 c2976b3, int i10) {
        c2976b3.zzd |= 1;
        c2976b3.zze = i10;
    }

    public static X2 J() {
        return (X2) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", Y2.f28922a, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2976b3();
        }
        C2971a3 c2971a3 = null;
        if (i11 == 4) {
            return new X2(c2971a3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
