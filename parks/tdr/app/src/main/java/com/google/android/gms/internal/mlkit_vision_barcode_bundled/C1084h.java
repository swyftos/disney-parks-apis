package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1084h extends AbstractC1071e1 implements J1 {
    private static final C1084h zzb;
    private int zzd;
    private i4 zzj;
    private U3 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private InterfaceC1101k1 zzg = AbstractC1071e1.v();
    private String zzh = "";
    private String zzi = "";

    static {
        C1084h c1084h = new C1084h();
        zzb = c1084h;
        AbstractC1071e1.C(C1084h.class, c1084h);
        AbstractC1071e1.o(U3.L(), c1084h, c1084h, null, 308676116, C2.l, C1084h.class);
    }

    private C1084h() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", C1079g.a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new C1084h();
        }
        C1069e c1069e = null;
        if (i2 == 4) {
            return new C1074f(c1069e);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
