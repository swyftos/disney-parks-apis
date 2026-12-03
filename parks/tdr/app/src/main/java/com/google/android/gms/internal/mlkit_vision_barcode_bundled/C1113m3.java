package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1113m3 extends AbstractC1071e1 implements J1 {
    private static final C1113m3 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzg = true;
    private String zzl = "";
    private String zzm = "";

    static {
        C1113m3 c1113m3 = new C1113m3();
        zzb = c1113m3;
        AbstractC1071e1.C(C1113m3.class, c1113m3);
    }

    private C1113m3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            InterfaceC1091i1 interfaceC1091i1 = C1123o3.a;
            InterfaceC1091i1 interfaceC1091i2 = C1103k3.a;
            InterfaceC1091i1 interfaceC1091i3 = C1118n3.a;
            return AbstractC1071e1.z(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", interfaceC1091i1, "zzg", "zzh", interfaceC1091i2, "zzi", interfaceC1091i3, "zzj", interfaceC1091i3, "zzk", interfaceC1091i3, "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new C1113m3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new C1108l3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
