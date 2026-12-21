package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2812w1 extends J3 implements InterfaceC2760o4 {
    private static final C2812w1 zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        C2812w1 c2812w1 = new C2812w1();
        zza = c2812w1;
        J3.r(C2812w1.class, c2812w1);
    }

    private C2812w1() {
    }

    public static C2805v1 w() {
        return (C2805v1) zza.s();
    }

    static /* synthetic */ void y(C2812w1 c2812w1, String str) {
        str.getClass();
        c2812w1.zze |= 1;
        c2812w1.zzf = str;
    }

    static /* synthetic */ void z(C2812w1 c2812w1, long j10) {
        c2812w1.zze |= 2;
        c2812w1.zzg = j10;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2812w1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new C2805v1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }
}
