package p055t5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: t5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1902a extends AbstractC1071e1<C1902a, o> implements J1 {
    private static final C1902a zzb;
    private int zzd;
    private m zze;
    private e zzf;
    private u zzg;

    static {
        C1902a c1902a = new C1902a();
        zzb = c1902a;
        AbstractC1071e1.C(C1902a.class, c1902a);
    }

    private C1902a() {
    }

    public static o J() {
        return (o) zzb.m();
    }

    static /* synthetic */ void L(C1902a c1902a, m mVar) {
        mVar.getClass();
        c1902a.zze = mVar;
        c1902a.zzd |= 1;
    }

    static /* synthetic */ void M(C1902a c1902a, e eVar) {
        eVar.getClass();
        c1902a.zzf = eVar;
        c1902a.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C1902a();
        }
        n nVar = null;
        if (i2 == 4) {
            return new o(nVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
