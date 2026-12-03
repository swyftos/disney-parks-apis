package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1232k3 extends D1 implements InterfaceC1211g2 {
    private static final C1232k3 zzb;
    private int zzd;
    private int zzf;
    private C1187b3 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private H1 zzg = D1.u();
    private I1 zzh = D1.v();

    static {
        C1232k3 c1232k3 = new C1232k3();
        zzb = c1232k3;
        D1.A(C1232k3.class, c1232k3);
    }

    private C1232k3() {
    }

    @Override // com.google.android.gms.internal.play_billing.D1
    protected final Object l(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return D1.x(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", C1222i3.a, "zzg", C1207f3.a, "zzh", H3.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C1232k3();
        }
        C1227j3 c1227j3 = null;
        if (i2 == 4) {
            return new C1217h3(c1227j3);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
