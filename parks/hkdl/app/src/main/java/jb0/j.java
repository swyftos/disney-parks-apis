package jb0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class j extends zzeh implements zzfn {
    private static final j zzb;
    private zzeo zzd = zzeh.zzP();

    static {
        j jVar = new j();
        zzb = jVar;
        zzeh.zzV(j.class, jVar);
    }

    private j() {
    }

    public static i a() {
        return (i) zzb.zzG();
    }

    static /* synthetic */ void c(j jVar, g gVar) {
        gVar.getClass();
        zzeo zzeoVar = jVar.zzd;
        if (!zzeoVar.zzc()) {
            jVar.zzd = zzeh.zzQ(zzeoVar);
        }
        jVar.zzd.add(gVar);
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", g.class});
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
