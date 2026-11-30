package sd0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class h extends zzeh implements zzfn {
    private static final h zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        h hVar = new h();
        zzb = hVar;
        zzeh.zzV(h.class, hVar);
    }

    private h() {
    }

    public static g c() {
        return (g) zzb.zzG();
    }

    static /* synthetic */ void e(h hVar, int i) {
        hVar.zzd |= 1;
        hVar.zze = i;
    }

    static /* synthetic */ void f(h hVar, int i) {
        hVar.zzd |= 2;
        hVar.zzf = i;
    }

    public final int a() {
        return this.zze;
    }

    public final int b() {
        return this.zzf;
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new h();
        }
        b bVar = null;
        if (i2 == 4) {
            return new g(bVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
