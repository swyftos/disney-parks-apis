package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1085h0 extends AbstractC1071e1 implements J1 {
    private static final C1085h0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        C1085h0 c1085h0 = new C1085h0();
        zzb = c1085h0;
        AbstractC1071e1.C(C1085h0.class, c1085h0);
    }

    private C1085h0() {
    }

    public static C1085h0 K() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C1085h0();
        }
        C1055b0 c1055b0 = null;
        if (i2 == 4) {
            return new C1080g0(c1055b0);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String L() {
        return this.zzh;
    }

    public final String M() {
        return this.zze;
    }

    public final String N() {
        return this.zzj;
    }

    public final String O() {
        return this.zzi;
    }

    public final String P() {
        return this.zzg;
    }

    public final String Q() {
        return this.zzf;
    }

    public final String R() {
        return this.zzk;
    }
}
