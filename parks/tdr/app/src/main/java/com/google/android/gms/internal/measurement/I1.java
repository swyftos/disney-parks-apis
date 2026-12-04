package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I1 extends J3 implements InterfaceC0971o4 {
    private static final I1 zza;
    private int zze;
    private int zzf = 1;
    private P3 zzg = J3.n();

    static {
        I1 i1 = new I1();
        zza = i1;
        J3.r(I1.class, i1);
    }

    private I1() {
    }

    public static G1 w() {
        return (G1) zza.s();
    }

    static /* synthetic */ void y(I1 i1, C1023w1 c1023w1) {
        c1023w1.getClass();
        P3 p3 = i1.zzg;
        if (!p3.c()) {
            i1.zzg = J3.o(p3);
        }
        i1.zzg.add(c1023w1);
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", H1.a, "zzg", C1023w1.class});
        }
        if (i2 == 3) {
            return new I1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new G1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
