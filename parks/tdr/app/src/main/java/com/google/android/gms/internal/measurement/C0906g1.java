package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0906g1 extends J3 implements InterfaceC0971o4 {
    private static final C0906g1 zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = "";
    private P3 zzi = J3.n();
    private P3 zzj = J3.n();
    private P3 zzk = J3.n();
    private String zzl = "";
    private P3 zzn = J3.n();
    private P3 zzo = J3.n();
    private String zzp = "";

    static {
        C0906g1 c0906g1 = new C0906g1();
        zza = c0906g1;
        J3.r(C0906g1.class, c0906g1);
    }

    private C0906g1() {
    }

    public static C0898f1 A() {
        return (C0898f1) zza.s();
    }

    public static C0906g1 C() {
        return zza;
    }

    static /* synthetic */ void J(C0906g1 c0906g1, int i, C0890e1 c0890e1) {
        c0890e1.getClass();
        P3 p3 = c0906g1.zzj;
        if (!p3.c()) {
            c0906g1.zzj = J3.o(p3);
        }
        c0906g1.zzj.set(i, c0890e1);
    }

    public final String D() {
        return this.zzg;
    }

    public final String E() {
        return this.zzp;
    }

    public final List F() {
        return this.zzk;
    }

    public final List G() {
        return this.zzo;
    }

    public final List H() {
        return this.zzn;
    }

    public final List I() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzm;
    }

    public final boolean M() {
        return (this.zze & 2) != 0;
    }

    public final boolean N() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return J3.q(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", C0938k1.class, "zzj", C0890e1.class, "zzk", I0.class, "zzl", "zzm", "zzn", V1.class, "zzo", C0874c1.class, "zzp"});
        }
        if (i2 == 3) {
            return new C0906g1();
        }
        Z0 z0 = null;
        if (i2 == 4) {
            return new C0898f1(z0);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzn.size();
    }

    public final int x() {
        return this.zzj.size();
    }

    public final long y() {
        return this.zzf;
    }

    public final C0890e1 z(int i) {
        return (C0890e1) this.zzj.get(i);
    }
}
