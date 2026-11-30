package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Log;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class zzcw<T> {

    @Nullable
    private static volatile zzde zzb = null;
    private static volatile boolean zzc = false;
    private final zzdf zzf;
    private final String zzg;
    private final T zzh;
    private volatile int zzj;
    private volatile T zzk;
    private final boolean zzl;
    private static final Object zza = new Object();
    private static final AtomicReference<Collection<zzcw<?>>> zzd = new AtomicReference<>();
    private static zzdj zze = new zzdj(zzcy.zza);
    private static final AtomicInteger zzi = new AtomicInteger();

    @Deprecated
    public static void zza(final Context context) {
        synchronized (zza) {
            zzde zzdeVar = zzb;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (zzdeVar == null || zzdeVar.zza() != context) {
                zzci.zzc();
                zzdh.zza();
                zzcr.zza();
                zzb = new zzcj(context, zzdu.zza(new zzdv(context) { // from class: com.google.android.gms.internal.measurement.zzcz
                    private final Context zza;

                    {
                        this.zza = context;
                    }

                    @Override // com.google.android.gms.internal.measurement.zzdv
                    public final Object zza() {
                        return zzcw.zzb(this.zza);
                    }
                }));
                zzi.incrementAndGet();
            }
        }
    }

    static final /* synthetic */ boolean zzd() {
        return true;
    }

    abstract T zza(Object obj);

    static void zza() {
        zzi.incrementAndGet();
    }

    private zzcw(zzdf zzdfVar, String str, T t, boolean z) {
        this.zzj = -1;
        if (zzdfVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zzf = zzdfVar;
        this.zzg = str;
        this.zzh = t;
        this.zzl = z;
    }

    private final String zza(String str) {
        if (str != null && str.isEmpty()) {
            return this.zzg;
        }
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf(this.zzg);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    public final String zzb() {
        return zza(this.zzf.zzd);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:30:0x0082, B:32:0x008c, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:28:0x0078, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:39:0x00b7, B:38:0x00b1, B:57:0x0110), top: B:64:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4 A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:30:0x0082, B:32:0x008c, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:28:0x0078, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:39:0x00b7, B:38:0x00b1, B:57:0x0110), top: B:64:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:30:0x0082, B:32:0x008c, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:28:0x0078, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:39:0x00b7, B:38:0x00b1, B:57:0x0110), top: B:64:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:30:0x0082, B:32:0x008c, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:28:0x0078, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:39:0x00b7, B:38:0x00b1, B:57:0x0110), top: B:64:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0105 A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:30:0x0082, B:32:0x008c, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:28:0x0078, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:39:0x00b7, B:38:0x00b1, B:57:0x0110), top: B:64:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0108 A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:30:0x0082, B:32:0x008c, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:28:0x0078, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:39:0x00b7, B:38:0x00b1, B:57:0x0110), top: B:64:0x001c }] */
    public final T zzc() {
        T tZza;
        Object objZza;
        zzdr<zzcs> zzdrVarZza;
        String strZza;
        zzcm zzcmVarZza;
        Object objZza2;
        if (!this.zzl) {
            zzdq.zzb(zze.zza(this.zzg), "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i = zzi.get();
        if (this.zzj < i) {
            synchronized (this) {
                if (this.zzj < i) {
                    zzde zzdeVar = zzb;
                    boolean z = true;
                    zzdq.zzb(zzdeVar != null, "Must call PhenotypeFlag.init() first");
                    String str = (String) zzcr.zza(zzdeVar.zza()).zza("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                    if (str == null || !zzcf.zzb.matcher(str).matches()) {
                        z = false;
                    }
                    if (!z) {
                        if (this.zzf.zzb != null) {
                            zzcmVarZza = zzcu.zza(zzdeVar.zza(), this.zzf.zzb) ? zzci.zza(zzdeVar.zza().getContentResolver(), this.zzf.zzb) : null;
                        } else {
                            zzcmVarZza = zzdh.zza(zzdeVar.zza(), (String) null);
                        }
                        if (zzcmVarZza != null && (objZza2 = zzcmVarZza.zza(zzb())) != null) {
                            tZza = zza(objZza2);
                        }
                        if (tZza == null) {
                            objZza = zzcr.zza(zzdeVar.zza()).zza(zza(this.zzf.zzc));
                            if (objZza != null) {
                                tZza = zza(objZza);
                            } else {
                                tZza = null;
                            }
                            if (tZza != null) {
                                tZza = this.zzh;
                            }
                        }
                        zzdrVarZza = zzdeVar.zzb().zza();
                        if (zzdrVarZza.zza()) {
                            strZza = zzdrVarZza.zzb().zza(this.zzf.zzb, null, this.zzf.zzd, this.zzg);
                            if (strZza == null) {
                                tZza = this.zzh;
                            } else {
                                tZza = zza((Object) strZza);
                            }
                        }
                        this.zzk = tZza;
                        this.zzj = i;
                    } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                        String strValueOf = String.valueOf(zzb());
                        Log.d("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
                    }
                    tZza = null;
                    if (tZza == null) {
                        objZza = zzcr.zza(zzdeVar.zza()).zza(zza(this.zzf.zzc));
                        if (objZza != null) {
                            tZza = zza(objZza);
                        } else {
                            tZza = null;
                        }
                        if (tZza != null) {
                            tZza = this.zzh;
                        }
                    }
                    zzdrVarZza = zzdeVar.zzb().zza();
                    if (zzdrVarZza.zza()) {
                        strZza = zzdrVarZza.zzb().zza(this.zzf.zzb, null, this.zzf.zzd, this.zzg);
                        if (strZza == null) {
                            tZza = this.zzh;
                        } else {
                            tZza = zza((Object) strZza);
                        }
                    }
                    this.zzk = tZza;
                    this.zzj = i;
                }
            }
        }
        return this.zzk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcw<Long> zzb(zzdf zzdfVar, String str, long j, boolean z) {
        return new zzdb(zzdfVar, str, Long.valueOf(j), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcw<Boolean> zzb(zzdf zzdfVar, String str, boolean z, boolean z2) {
        return new zzda(zzdfVar, str, Boolean.valueOf(z), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcw<Double> zzb(zzdf zzdfVar, String str, double d, boolean z) {
        return new zzdd(zzdfVar, str, Double.valueOf(d), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcw<String> zzb(zzdf zzdfVar, String str, String str2, boolean z) {
        return new zzdc(zzdfVar, str, str2, true);
    }

    static final /* synthetic */ zzdr zzb(Context context) {
        new zzcv();
        return zzcv.zza(context);
    }

    /* synthetic */ zzcw(zzdf zzdfVar, String str, Object obj, boolean z, zzdb zzdbVar) {
        this(zzdfVar, str, obj, z);
    }
}
