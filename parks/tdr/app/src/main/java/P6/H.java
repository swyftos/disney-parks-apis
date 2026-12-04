package P6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H extends AbstractC1071e1 implements J1 {
    private static final H zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        H h = new H();
        zzb = h;
        AbstractC1071e1.C(H.class, h);
    }

    private H() {
    }

    public static H K() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new H();
        }
        C0735b c0735b = null;
        if (i2 == 4) {
            return new G(c0735b);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String L() {
        return this.zzk;
    }

    public final String M() {
        return this.zzl;
    }

    public final String N() {
        return this.zzj;
    }

    public final String O() {
        return this.zzm;
    }

    public final String P() {
        return this.zzq;
    }

    public final String Q() {
        return this.zze;
    }

    public final String R() {
        return this.zzp;
    }

    public final String S() {
        return this.zzf;
    }

    public final String T() {
        return this.zzi;
    }

    public final String U() {
        return this.zzo;
    }

    public final String V() {
        return this.zzr;
    }

    public final String W() {
        return this.zzh;
    }

    public final String X() {
        return this.zzn;
    }

    public final String Y() {
        return this.zzg;
    }
}
