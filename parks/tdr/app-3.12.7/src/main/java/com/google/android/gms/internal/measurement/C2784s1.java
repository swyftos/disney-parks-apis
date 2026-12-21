package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2784s1 extends J3 implements InterfaceC2760o4 {
    private static final C2784s1 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        C2784s1 c2784s1 = new C2784s1();
        zza = c2784s1;
        J3.r(C2784s1.class, c2784s1);
    }

    private C2784s1() {
    }

    static /* synthetic */ void A(C2784s1 c2784s1, int i10) {
        c2784s1.zze |= 1;
        c2784s1.zzf = i10;
    }

    static /* synthetic */ void B(C2784s1 c2784s1, long j10) {
        c2784s1.zze |= 2;
        c2784s1.zzg = j10;
    }

    public static C2777r1 y() {
        return (C2777r1) zza.s();
    }

    public final boolean C() {
        return (this.zze & 2) != 0;
    }

    public final boolean D() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2784s1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new C2777r1(c2735l1);
        }
        if (i11 != 5) {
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
