package p241s5;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: renamed from: s5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C4870a extends AbstractC2860e1<C4870a, o> implements J1 {
    private static final C4870a zzb;
    private int zzd;
    private m zze;
    private e zzf;
    private u zzg;

    static {
        C4870a c4870a = new C4870a();
        zzb = c4870a;
        AbstractC2860e1.C(C4870a.class, c4870a);
    }

    private C4870a() {
    }

    public static o J() {
        return (o) zzb.m();
    }

    static /* synthetic */ void L(C4870a c4870a, m mVar) {
        mVar.getClass();
        c4870a.zze = mVar;
        c4870a.zzd |= 1;
    }

    static /* synthetic */ void M(C4870a c4870a, e eVar) {
        eVar.getClass();
        c4870a.zzf = eVar;
        c4870a.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C4870a();
        }
        n nVar = null;
        if (i11 == 4) {
            return new o(nVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
