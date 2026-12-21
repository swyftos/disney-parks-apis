package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2771q1 extends J3 implements InterfaceC2760o4 {
    private static final C2771q1 zza;
    private int zze;
    private int zzf;
    private K1 zzg;
    private K1 zzh;
    private boolean zzi;

    static {
        C2771q1 c2771q1 = new C2771q1();
        zza = c2771q1;
        J3.r(C2771q1.class, c2771q1);
    }

    private C2771q1() {
    }

    static /* synthetic */ void B(C2771q1 c2771q1, int i10) {
        c2771q1.zze |= 1;
        c2771q1.zzf = i10;
    }

    static /* synthetic */ void C(C2771q1 c2771q1, K1 k10) {
        k10.getClass();
        c2771q1.zzg = k10;
        c2771q1.zze |= 2;
    }

    static /* synthetic */ void D(C2771q1 c2771q1, K1 k10) {
        c2771q1.zzh = k10;
        c2771q1.zze |= 4;
    }

    static /* synthetic */ void E(C2771q1 c2771q1, boolean z10) {
        c2771q1.zze |= 8;
        c2771q1.zzi = z10;
    }

    public static C2764p1 x() {
        return (C2764p1) zza.s();
    }

    public final K1 A() {
        K1 k10 = this.zzh;
        return k10 == null ? K1.D() : k10;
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
    protected final Object v(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J3.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2771q1();
        }
        C2735l1 c2735l1 = null;
        if (i11 == 4) {
            return new C2764p1(c2735l1);
        }
        if (i11 != 5) {
            return null;
        }
        return zza;
    }

    public final int w() {
        return this.zzf;
    }

    public final K1 z() {
        K1 k10 = this.zzg;
        return k10 == null ? K1.D() : k10;
    }
}
