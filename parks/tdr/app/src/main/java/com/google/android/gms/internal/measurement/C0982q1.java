package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0982q1 extends J3 implements InterfaceC0971o4 {
    private static final C0982q1 zza;
    private int zze;
    private int zzf;
    private K1 zzg;
    private K1 zzh;
    private boolean zzi;

    static {
        C0982q1 c0982q1 = new C0982q1();
        zza = c0982q1;
        J3.r(C0982q1.class, c0982q1);
    }

    private C0982q1() {
    }

    static /* synthetic */ void B(C0982q1 c0982q1, int i) {
        c0982q1.zze |= 1;
        c0982q1.zzf = i;
    }

    static /* synthetic */ void C(C0982q1 c0982q1, K1 k1) {
        k1.getClass();
        c0982q1.zzg = k1;
        c0982q1.zze |= 2;
    }

    static /* synthetic */ void D(C0982q1 c0982q1, K1 k1) {
        c0982q1.zzh = k1;
        c0982q1.zze |= 4;
    }

    static /* synthetic */ void E(C0982q1 c0982q1, boolean z) {
        c0982q1.zze |= 8;
        c0982q1.zzi = z;
    }

    public static C0975p1 x() {
        return (C0975p1) zza.s();
    }

    public final K1 A() {
        K1 k1 = this.zzh;
        return k1 == null ? K1.D() : k1;
    }

    public final boolean F() {
        return this.zzi;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    public final boolean H() {
        return (this.zze & 8) != 0;
    }

    public final boolean I() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C0982q1();
        }
        C0946l1 c0946l1 = null;
        if (i2 == 4) {
            return new C0975p1(c0946l1);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzf;
    }

    public final K1 z() {
        K1 k1 = this.zzg;
        return k1 == null ? K1.D() : k1;
    }
}
