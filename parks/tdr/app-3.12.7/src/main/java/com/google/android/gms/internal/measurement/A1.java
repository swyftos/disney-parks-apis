package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A1 extends J3 implements InterfaceC2760o4 {
    private static final A1 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private C2757o1 zzh;

    static {
        A1 a10 = new A1();
        zza = a10;
        J3.r(A1.class, a10);
    }

    private A1() {
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new A1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new C2833z1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }
}
