package p241s5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2895l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class j extends AbstractC2860e1 implements J1 {
    private static final j zzb;
    private InterfaceC2895l1 zzd = AbstractC2860e1.w();

    static {
        j jVar = new j();
        zzb = jVar;
        AbstractC2860e1.C(j.class, jVar);
    }

    private j() {
    }

    public static i J() {
        return (i) zzb.m();
    }

    static /* synthetic */ void L(j jVar, g gVar) {
        gVar.getClass();
        InterfaceC2895l1 interfaceC2895l1 = jVar.zzd;
        if (!interfaceC2895l1.c()) {
            jVar.zzd = AbstractC2860e1.x(interfaceC2895l1);
        }
        jVar.zzd.add(gVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", g.class});
        }
        if (i11 == 3) {
            return new j();
        }
        h hVar = null;
        if (i11 == 4) {
            return new i(hVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
