package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2931s3 extends AbstractC2860e1 implements J1 {
    private static final C2931s3 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private D0 zzh = D0.f27767b;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        C2931s3 c2931s3 = new C2931s3();
        zzb = c2931s3;
        AbstractC2860e1.C(C2931s3.class, c2931s3);
    }

    private C2931s3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            InterfaceC2880i1 interfaceC2880i1 = C2922q3.f28691a;
            InterfaceC2880i1 interfaceC2880i2 = C2926r3.f28701a;
            return AbstractC2860e1.z(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", interfaceC2880i1, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", interfaceC2880i2, "zzn", interfaceC2880i2, "zzo"});
        }
        if (i11 == 3) {
            return new C2931s3();
        }
        F2 f10 = null;
        if (i11 == 4) {
            return new C2917p3(f10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
