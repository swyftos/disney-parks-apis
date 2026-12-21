package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2695g1 extends J3 implements InterfaceC2760o4 {
    private static final C2695g1 zza;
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
        C2695g1 c2695g1 = new C2695g1();
        zza = c2695g1;
        J3.r(C2695g1.class, c2695g1);
    }

    private C2695g1() {
    }

    public static C2687f1 A() {
        return (C2687f1) zza.s();
    }

    public static C2695g1 C() {
        return zza;
    }

    static /* synthetic */ void J(C2695g1 c2695g1, int i10, C2679e1 c2679e1) {
        c2679e1.getClass();
        P3 p10 = c2695g1.zzj;
        if (!p10.c()) {
            c2695g1.zzj = J3.o(p10);
        }
        c2695g1.zzj.set(i10, c2679e1);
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

    public final boolean M() {
        return this.zzm;
    }

    public final boolean N() {
        return (this.zze & 2) != 0;
    }

    public final boolean O() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.J3
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", C2727k1.class, "zzj", C2679e1.class, "zzk", I0.class, "zzl", "zzm", "zzn", V1.class, "zzo", C2663c1.class, "zzp"});
        }
        if (i11 == 3) {
            return new C2695g1();
        }
        Z0 z10 = null;
        if (i11 == 4) {
            return new C2687f1(z10);
        }
        if (i11 != 5) {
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

    public final C2679e1 z(int i10) {
        return (C2679e1) this.zzj.get(i10);
    }
}
