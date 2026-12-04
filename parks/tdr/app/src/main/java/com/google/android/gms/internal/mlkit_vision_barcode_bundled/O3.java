package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O3 extends AbstractC1071e1 implements J1 {
    private static final O3 zzb;
    private int zzd;
    private int zze;
    private I3 zzf;
    private C1113m3 zzg;
    private L2 zzh;
    private C1167x3 zzi;
    private C1083g3 zzj;
    private Q2 zzk;
    private R3 zzl;
    private T2 zzm;
    private C1142s3 zzn;
    private C1157v3 zzo;
    private C1157v3 zzp;
    private C1157v3 zzq;
    private boolean zzr;
    private C1098j3 zzs;
    private int zzt = -1;
    private boolean zzu;
    private M3 zzv;
    private N2 zzw;

    static {
        O3 o3 = new O3();
        zzb = o3;
        AbstractC1071e1.C(O3.class, o3);
    }

    private O3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1
    protected final Object I(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return AbstractC1071e1.z(zzb, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\n\u0007ဉ\u000b\bဉ\f\tဇ\r\nဉ\u0005\u000bဉ\u000e\fဉ\u0006\rဉ\u0007\u000eင\u000f\u000fဉ\b\u0010ဇ\u0010\u0011ဉ\u0011\u0012ဉ\t\u0013ဉ\u0012", new Object[]{"zzd", "zze", U2.a, "zzf", "zzg", "zzh", "zzi", "zzo", "zzp", "zzq", "zzr", "zzj", "zzs", "zzk", "zzl", "zzt", "zzm", "zzu", "zzv", "zzn", "zzw"});
        }
        if (i2 == 3) {
            return new O3();
        }
        F2 f2 = null;
        if (i2 == 4) {
            return new N3(f2);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
