package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1023w1 extends J3 implements InterfaceC0971o4 {
    private static final C1023w1 zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        C1023w1 c1023w1 = new C1023w1();
        zza = c1023w1;
        J3.r(C1023w1.class, c1023w1);
    }

    private C1023w1() {
    }

    public static C1016v1 w() {
        return (C1016v1) zza.s();
    }

    static /* synthetic */ void y(C1023w1 c1023w1, String str) {
        str.getClass();
        c1023w1.zze |= 1;
        c1023w1.zzf = str;
    }

    static /* synthetic */ void z(C1023w1 c1023w1, long j) {
        c1023w1.zze |= 2;
        c1023w1.zzg = j;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C1023w1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new C1016v1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
