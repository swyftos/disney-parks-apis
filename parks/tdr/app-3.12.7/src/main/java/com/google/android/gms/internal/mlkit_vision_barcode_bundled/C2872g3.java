package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2872g3 extends AbstractC2860e1 implements J1 {
    private static final C2872g3 zzb;
    private int zzd;
    private int zze;
    private Y2 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private InterfaceC2895l1 zzf = AbstractC2860e1.w();
    private int zzg = -1;
    private String zzi = "";
    private InterfaceC2890k1 zzl = AbstractC2860e1.v();
    private String zzm = "";

    static {
        C2872g3 c2872g3 = new C2872g3();
        zzb = c2872g3;
        AbstractC2860e1.C(C2872g3.class, c2872g3);
    }

    private C2872g3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", C2847b3.f27927a, "zzf", C2842a3.class, "zzg", "zzh", "zzi", "zzj", C2857d3.f28603a, "zzk", C2862e3.f28604a, "zzl", "zzm", "zzn", C2867f3.f28611a});
        }
        if (i11 == 3) {
            return new C2872g3();
        }
        F2 f10 = null;
        if (i11 == 4) {
            return new C2852c3(f10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
