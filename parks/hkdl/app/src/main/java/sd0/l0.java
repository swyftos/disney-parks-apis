package sd0;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l0 extends zzeh implements zzfn {
    private static final l0 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        l0 l0Var = new l0();
        zzb = l0Var;
        zzeh.zzV(l0.class, l0Var);
    }

    private l0() {
    }

    public static l0 b() {
        return zzb;
    }

    public final int c() {
        int iA = k0.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzg;
    }

    protected final Object zzg(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzeh.zzS(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", j0.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new l0();
        }
        b bVar = null;
        if (i2 == 4) {
            return new i0(bVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
