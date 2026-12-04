package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0890e1 extends J3 implements InterfaceC0971o4 {
    private static final C0890e1 zza;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        C0890e1 c0890e1 = new C0890e1();
        zza = c0890e1;
        J3.r(C0890e1.class, c0890e1);
    }

    private C0890e1() {
    }

    static /* synthetic */ void z(C0890e1 c0890e1, String str) {
        str.getClass();
        c0890e1.zze |= 1;
        c0890e1.zzf = str;
    }

    public final boolean A() {
        return this.zzg;
    }

    public final boolean B() {
        return this.zzh;
    }

    public final boolean C() {
        return (this.zze & 2) != 0;
    }

    public final boolean D() {
        return (this.zze & 4) != 0;
    }

    public final boolean E() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C0890e1();
        }
        Z0 z0 = null;
        if (i2 == 4) {
            return new C0882d1(z0);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzi;
    }

    public final String y() {
        return this.zzf;
    }
}
