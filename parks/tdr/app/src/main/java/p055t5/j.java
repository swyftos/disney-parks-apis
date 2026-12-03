package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1106l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class j extends AbstractC1071e1 implements J1 {
    private static final j zzb;
    private InterfaceC1106l1 zzd = AbstractC1071e1.w();

    static {
        j jVar = new j();
        zzb = jVar;
        AbstractC1071e1.C(j.class, jVar);
    }

    private j() {
    }

    public static i J() {
        return (i) zzb.m();
    }

    static /* synthetic */ void L(j jVar, g gVar) {
        gVar.getClass();
        InterfaceC1106l1 interfaceC1106l1 = jVar.zzd;
        if (!interfaceC1106l1.c()) {
            jVar.zzd = AbstractC1071e1.x(interfaceC1106l1);
        }
        jVar.zzd.add(gVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", g.class});
        }
        if (i2 == 3) {
            return new j();
        }
        h hVar = null;
        if (i2 == 4) {
            return new i(hVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
