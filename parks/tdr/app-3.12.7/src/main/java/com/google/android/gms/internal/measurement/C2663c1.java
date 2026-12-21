package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2663c1 extends J3 implements InterfaceC2760o4 {
    private static final C2663c1 zza;
    private int zze;
    private String zzf = "";
    private P3 zzg = J3.n();
    private boolean zzh;

    static {
        C2663c1 c2663c1 = new C2663c1();
        zza = c2663c1;
        J3.r(C2663c1.class, c2663c1);
    }

    private C2663c1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", C2711i1.class, "zzh"});
        }
        if (i11 == 3) {
            return new C2663c1();
        }
        Z0 z10 = null;
        if (i11 == 4) {
            return new C2647a1(z10);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final String x() {
        return this.zzf;
    }
}
