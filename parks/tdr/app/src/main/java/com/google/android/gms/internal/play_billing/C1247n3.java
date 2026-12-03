package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1247n3 extends D1 implements InterfaceC1211g2 {
    private static final C1247n3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        C1247n3 c1247n3 = new C1247n3();
        zzb = c1247n3;
        D1.A(C1247n3.class, c1247n3);
    }

    private C1247n3() {
    }

    static /* synthetic */ void E(C1247n3 c1247n3, int i) {
        c1247n3.zzd |= 128;
        c1247n3.zzl = i;
    }

    static /* synthetic */ void F(C1247n3 c1247n3, int i) {
        c1247n3.zzd |= 256;
        c1247n3.zzm = i;
    }

    static /* synthetic */ void G(C1247n3 c1247n3, int i) {
        c1247n3.zzd |= 8;
        c1247n3.zzh = i;
    }

    static /* synthetic */ void H(C1247n3 c1247n3, long j) {
        c1247n3.zzd |= 16;
        c1247n3.zzi = j;
    }

    static /* synthetic */ void I(C1247n3 c1247n3, long j) {
        c1247n3.zzd |= 32;
        c1247n3.zzj = j;
    }

    static /* synthetic */ void J(C1247n3 c1247n3, long j) {
        c1247n3.zzd |= 512;
        c1247n3.zzn = 772604006L;
    }

    static /* synthetic */ void K(C1247n3 c1247n3, String str) {
        str.getClass();
        c1247n3.zzd |= 4;
        c1247n3.zzg = str;
    }

    static /* synthetic */ void L(C1247n3 c1247n3, boolean z) {
        c1247n3.zzd |= 64;
        c1247n3.zzk = z;
    }

    static /* synthetic */ void M(C1247n3 c1247n3, String str) {
        str.getClass();
        c1247n3.zzd |= 1;
        c1247n3.zze = str;
    }

    static /* synthetic */ void N(C1247n3 c1247n3, String str) {
        c1247n3.zzd |= 2;
        c1247n3.zzf = str;
    }

    public static C1237l3 O() {
        return (C1237l3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new C1247n3();
        }
        C1242m3 c1242m3 = null;
        if (i2 == 4) {
            return new C1237l3(c1242m3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
