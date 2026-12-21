package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2873h extends AbstractC2860e1 implements J1 {
    private static final C2873h zzb;
    private int zzd;
    private i4 zzj;
    private U3 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private InterfaceC2890k1 zzg = AbstractC2860e1.v();
    private String zzh = "";
    private String zzi = "";

    static {
        C2873h c2873h = new C2873h();
        zzb = c2873h;
        AbstractC2860e1.C(C2873h.class, c2873h);
        AbstractC2860e1.o(U3.L(), c2873h, c2873h, null, 308676116, C2.f27757l, C2873h.class);
    }

    private C2873h() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", C2868g.f28612a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i11 == 3) {
            return new C2873h();
        }
        C2858e c2858e = null;
        if (i11 == 4) {
            return new C2863f(c2858e);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
