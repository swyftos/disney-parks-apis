package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1105l0 extends AbstractC1071e1 implements J1 {
    private static final C1105l0 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C1105l0 c1105l0 = new C1105l0();
        zzb = c1105l0;
        AbstractC1071e1.C(C1105l0.class, c1105l0);
    }

    private C1105l0() {
    }

    public static C1105l0 K() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C1095j0.a, "zzf"});
        }
        if (i2 == 3) {
            return new C1105l0();
        }
        C1055b0 c1055b0 = null;
        if (i2 == 4) {
            return new C1090i0(c1055b0);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String L() {
        return this.zzf;
    }

    public final int M() {
        int iA = C1100k0.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
