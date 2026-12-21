package L6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H extends AbstractC2860e1 implements J1 {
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
        H h10 = new H();
        zzb = h10;
        AbstractC2860e1.C(H.class, h10);
    }

    private H() {
    }

    public static H K() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1
    protected final Object I(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2860e1.z(zzb, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new H();
        }
        C1414b c1414b = null;
        if (i11 == 4) {
            return new G(c1414b);
        }
        if (i11 != 5) {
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
