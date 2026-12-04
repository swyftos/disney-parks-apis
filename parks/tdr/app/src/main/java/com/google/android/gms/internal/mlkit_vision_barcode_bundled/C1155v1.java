package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1155v1 extends AbstractC1071e1 implements J1 {
    private static final C1155v1 zzb;
    private int zzd;
    private U3 zzi;
    private C1155v1 zzj;
    private i4 zzk;
    private byte zzl = 2;
    private String zze = "";
    private InterfaceC1106l1 zzf = AbstractC1071e1.w();
    private InterfaceC1106l1 zzg = AbstractC1071e1.w();
    private InterfaceC1106l1 zzh = AbstractC1071e1.w();

    static {
        C1155v1 c1155v1 = new C1155v1();
        zzb = c1155v1;
        AbstractC1071e1.C(C1155v1.class, c1155v1);
        AbstractC1071e1.o(U3.L(), c1155v1, c1155v1, null, 12208774, C2.l, C1155v1.class);
    }

    private C1155v1() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", C1172y3.class, "zzh", C1172y3.class, "zzg", X3.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C1155v1();
        }
        C1164x0 c1164x0 = null;
        if (i2 == 4) {
            return new X0(c1164x0);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
