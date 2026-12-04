package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1142s3 extends AbstractC1071e1 implements J1 {
    private static final C1142s3 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private D0 zzh = D0.b;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        C1142s3 c1142s3 = new C1142s3();
        zzb = c1142s3;
        AbstractC1071e1.C(C1142s3.class, c1142s3);
    }

    private C1142s3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            InterfaceC1091i1 interfaceC1091i1 = C1133q3.a;
            InterfaceC1091i1 interfaceC1091i2 = C1137r3.a;
            return AbstractC1071e1.z(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", interfaceC1091i1, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", interfaceC1091i2, "zzn", interfaceC1091i2, "zzo"});
        }
        if (i2 == 3) {
            return new C1142s3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new C1128p3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
