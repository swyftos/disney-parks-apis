package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3036n3 extends D1 implements InterfaceC3000g2 {
    private static final C3036n3 zzb;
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
        C3036n3 c3036n3 = new C3036n3();
        zzb = c3036n3;
        D1.A(C3036n3.class, c3036n3);
    }

    private C3036n3() {
    }

    static /* synthetic */ void E(C3036n3 c3036n3, int i10) {
        c3036n3.zzd |= 128;
        c3036n3.zzl = i10;
    }

    static /* synthetic */ void F(C3036n3 c3036n3, int i10) {
        c3036n3.zzd |= 256;
        c3036n3.zzm = i10;
    }

    static /* synthetic */ void G(C3036n3 c3036n3, int i10) {
        c3036n3.zzd |= 8;
        c3036n3.zzh = i10;
    }

    static /* synthetic */ void H(C3036n3 c3036n3, long j10) {
        c3036n3.zzd |= 16;
        c3036n3.zzi = j10;
    }

    static /* synthetic */ void I(C3036n3 c3036n3, long j10) {
        c3036n3.zzd |= 32;
        c3036n3.zzj = j10;
    }

    static /* synthetic */ void J(C3036n3 c3036n3, long j10) {
        c3036n3.zzd |= 512;
        c3036n3.zzn = 772604006L;
    }

    static /* synthetic */ void K(C3036n3 c3036n3, String str) {
        str.getClass();
        c3036n3.zzd |= 4;
        c3036n3.zzg = str;
    }

    static /* synthetic */ void L(C3036n3 c3036n3, boolean z10) {
        c3036n3.zzd |= 64;
        c3036n3.zzk = z10;
    }

    static /* synthetic */ void M(C3036n3 c3036n3, String str) {
        str.getClass();
        c3036n3.zzd |= 1;
        c3036n3.zze = str;
    }

    static /* synthetic */ void N(C3036n3 c3036n3, String str) {
        c3036n3.zzd |= 2;
        c3036n3.zzf = str;
    }

    public static C3026l3 O() {
        return (C3026l3) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return D1.x(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new C3036n3();
        }
        C3031m3 c3031m3 = null;
        if (i11 == 4) {
            return new C3026l3(c3031m3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
