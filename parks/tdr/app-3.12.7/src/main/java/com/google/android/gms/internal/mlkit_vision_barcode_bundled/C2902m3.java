package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2902m3 extends AbstractC2860e1 implements J1 {
    private static final C2902m3 zzb;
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
        C2902m3 c2902m3 = new C2902m3();
        zzb = c2902m3;
        AbstractC2860e1.C(C2902m3.class, c2902m3);
    }

    private C2902m3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            InterfaceC2880i1 interfaceC2880i1 = C2912o3.f28659a;
            InterfaceC2880i1 interfaceC2880i2 = C2892k3.f28620a;
            InterfaceC2880i1 interfaceC2880i3 = C2907n3.f28651a;
            return AbstractC2860e1.z(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", interfaceC2880i1, "zzg", "zzh", interfaceC2880i2, "zzi", interfaceC2880i3, "zzj", interfaceC2880i3, "zzk", interfaceC2880i3, "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new C2902m3();
        }
        F2 f10 = null;
        if (i11 == 4) {
            return new C2897l3(f10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
