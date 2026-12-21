package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I1 extends J3 implements InterfaceC2760o4 {
    private static final I1 zza;
    private int zze;
    private int zzf = 1;
    private P3 zzg = J3.n();

    static {
        I1 i10 = new I1();
        zza = i10;
        J3.r(I1.class, i10);
    }

    private I1() {
    }

    public static G1 w() {
        return (G1) zza.s();
    }

    static /* synthetic */ void y(I1 i10, C2812w1 c2812w1) {
        c2812w1.getClass();
        P3 p10 = i10.zzg;
        if (!p10.c()) {
            i10.zzg = J3.o(p10);
        }
        i10.zzg.add(c2812w1);
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", H1.f27130a, "zzg", C2812w1.class});
        }
        if (i11 == 3) {
            return new I1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new G1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }
}
