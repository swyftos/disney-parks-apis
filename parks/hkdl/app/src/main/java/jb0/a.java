package jb0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class a extends zzeh<a, o> implements zzfn {
    private static final a zzb;
    private int zzd;
    private m zze;
    private e zzf;
    private u zzg;

    static {
        a aVar = new a();
        zzb = aVar;
        zzeh.zzV(a.class, aVar);
    }

    private a() {
    }

    public static o a() {
        return (o) zzb.zzG();
    }

    static /* synthetic */ void c(a aVar, m mVar) {
        mVar.getClass();
        aVar.zze = mVar;
        aVar.zzd |= 1;
    }

    static /* synthetic */ void d(a aVar, e eVar) {
        eVar.getClass();
        aVar.zzf = eVar;
        aVar.zzd |= 2;
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new a();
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
