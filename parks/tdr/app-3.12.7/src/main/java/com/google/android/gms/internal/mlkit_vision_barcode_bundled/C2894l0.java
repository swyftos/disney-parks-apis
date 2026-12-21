package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2894l0 extends AbstractC2860e1 implements J1 {
    private static final C2894l0 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C2894l0 c2894l0 = new C2894l0();
        zzb = c2894l0;
        AbstractC2860e1.C(C2894l0.class, c2894l0);
    }

    private C2894l0() {
    }

    public static C2894l0 K() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C2884j0.f28618a, "zzf"});
        }
        if (i11 == 3) {
            return new C2894l0();
        }
        C2844b0 c2844b0 = null;
        if (i11 == 4) {
            return new C2879i0(c2844b0);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final String L() {
        return this.zzf;
    }

    public final int M() {
        int iA = C2889k0.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
