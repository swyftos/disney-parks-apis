package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1083g3 extends AbstractC1071e1 implements J1 {
    private static final C1083g3 zzb;
    private int zzd;
    private int zze;
    private Y2 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private InterfaceC1106l1 zzf = AbstractC1071e1.w();
    private int zzg = -1;
    private String zzi = "";
    private InterfaceC1101k1 zzl = AbstractC1071e1.v();
    private String zzm = "";

    static {
        C1083g3 c1083g3 = new C1083g3();
        zzb = c1083g3;
        AbstractC1071e1.C(C1083g3.class, c1083g3);
    }

    private C1083g3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", C1058b3.a, "zzf", C1053a3.class, "zzg", "zzh", "zzi", "zzj", C1068d3.a, "zzk", C1073e3.a, "zzl", "zzm", "zzn", C1078f3.a});
        }
        if (i2 == 3) {
            return new C1083g3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new C1063c3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
