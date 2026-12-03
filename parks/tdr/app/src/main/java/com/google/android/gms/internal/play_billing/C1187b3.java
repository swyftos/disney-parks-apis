package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1187b3 extends D1 implements InterfaceC1211g2 {
    private static final C1187b3 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        C1187b3 c1187b3 = new C1187b3();
        zzb = c1187b3;
        D1.A(C1187b3.class, c1187b3);
    }

    private C1187b3() {
    }

    static /* synthetic */ void E(C1187b3 c1187b3, String str) {
        c1187b3.zzd |= 8;
        c1187b3.zzh = str;
    }

    static /* synthetic */ void F(C1187b3 c1187b3, String str) {
        str.getClass();
        c1187b3.zzd |= 2;
        c1187b3.zzf = str;
    }

    static /* synthetic */ void G(C1187b3 c1187b3, int i) {
        c1187b3.zzd |= 16;
        c1187b3.zzi = i;
    }

    static /* synthetic */ void H(C1187b3 c1187b3, Z2 z2) {
        c1187b3.zzg = z2.zza();
        c1187b3.zzd |= 4;
    }

    static /* synthetic */ void I(C1187b3 c1187b3, int i) {
        c1187b3.zzd |= 1;
        c1187b3.zze = i;
    }

    public static X2 J() {
        return (X2) zzb.p();
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", Y2.a, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C1187b3();
        }
        C1182a3 c1182a3 = null;
        if (i2 == 4) {
            return new X2(c1182a3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
