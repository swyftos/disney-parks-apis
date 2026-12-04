package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0995s1 extends J3 implements InterfaceC0971o4 {
    private static final C0995s1 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        C0995s1 c0995s1 = new C0995s1();
        zza = c0995s1;
        J3.r(C0995s1.class, c0995s1);
    }

    private C0995s1() {
    }

    static /* synthetic */ void A(C0995s1 c0995s1, int i) {
        c0995s1.zze |= 1;
        c0995s1.zzf = i;
    }

    static /* synthetic */ void B(C0995s1 c0995s1, long j) {
        c0995s1.zze |= 2;
        c0995s1.zzg = j;
    }

    public static C0988r1 y() {
        return (C0988r1) zza.s();
    }

    public final boolean C() {
        return (this.zze & 2) != 0;
    }

    public final boolean D() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C0995s1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new C0988r1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzf;
    }

    public final long x() {
        return this.zzg;
    }
}
