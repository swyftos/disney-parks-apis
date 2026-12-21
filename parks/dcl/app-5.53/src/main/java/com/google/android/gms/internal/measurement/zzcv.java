package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public abstract class zzcv<T> {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context zzb = null;
    private static volatile boolean zzc = false;
    private static volatile zzdj<zzdi<zzcr>> zze;
    private final zzdb zzf;
    private final String zzg;
    private final T zzh;
    private volatile int zzj;
    private volatile T zzk;
    private final boolean zzl;
    private static final Object zza = new Object();
    private static final AtomicReference<Collection<zzcv<?>>> zzd = new AtomicReference<>();
    private static final AtomicInteger zzi = new AtomicInteger();

    @Deprecated
    public static void zza(Context context) {
        synchronized (zza) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (zzb != context) {
                    zzch.zzc();
                    zzde.zza();
                    zzcq.zza();
                    zze = zzdm.zza(zzcy.zza);
                    zzb = context;
                    zzi.incrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    abstract T zza(Object obj);

    static void zza() {
        zzi.incrementAndGet();
    }

    private zzcv(zzdb zzdbVar, String str, T t, boolean z) {
        this.zzj = -1;
        if (zzdbVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zzf = zzdbVar;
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

    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0023, B:19:0x0038, B:21:0x003e, B:23:0x004a, B:27:0x0063, B:29:0x006d, B:47:0x00be, B:49:0x00cc, B:51:0x00e0, B:52:0x00e3, B:53:0x00e7, B:40:0x009f, B:42:0x00b3, B:46:0x00bc, B:25:0x005b, B:30:0x0072, B:32:0x007b, B:34:0x008d, B:36:0x0098, B:35:0x0092, B:54:0x00ec, B:55:0x00f3, B:56:0x00f4), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0023, B:19:0x0038, B:21:0x003e, B:23:0x004a, B:27:0x0063, B:29:0x006d, B:47:0x00be, B:49:0x00cc, B:51:0x00e0, B:52:0x00e3, B:53:0x00e7, B:40:0x009f, B:42:0x00b3, B:46:0x00bc, B:25:0x005b, B:30:0x0072, B:32:0x007b, B:34:0x008d, B:36:0x0098, B:35:0x0092, B:54:0x00ec, B:55:0x00f3, B:56:0x00f4), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0023, B:19:0x0038, B:21:0x003e, B:23:0x004a, B:27:0x0063, B:29:0x006d, B:47:0x00be, B:49:0x00cc, B:51:0x00e0, B:52:0x00e3, B:53:0x00e7, B:40:0x009f, B:42:0x00b3, B:46:0x00bc, B:25:0x005b, B:30:0x0072, B:32:0x007b, B:34:0x008d, B:36:0x0098, B:35:0x0092, B:54:0x00ec, B:55:0x00f3, B:56:0x00f4), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0023, B:19:0x0038, B:21:0x003e, B:23:0x004a, B:27:0x0063, B:29:0x006d, B:47:0x00be, B:49:0x00cc, B:51:0x00e0, B:52:0x00e3, B:53:0x00e7, B:40:0x009f, B:42:0x00b3, B:46:0x00bc, B:25:0x005b, B:30:0x0072, B:32:0x007b, B:34:0x008d, B:36:0x0098, B:35:0x0092, B:54:0x00ec, B:55:0x00f3, B:56:0x00f4), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0023, B:19:0x0038, B:21:0x003e, B:23:0x004a, B:27:0x0063, B:29:0x006d, B:47:0x00be, B:49:0x00cc, B:51:0x00e0, B:52:0x00e3, B:53:0x00e7, B:40:0x009f, B:42:0x00b3, B:46:0x00bc, B:25:0x005b, B:30:0x0072, B:32:0x007b, B:34:0x008d, B:36:0x0098, B:35:0x0092, B:54:0x00ec, B:55:0x00f3, B:56:0x00f4), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0023, B:19:0x0038, B:21:0x003e, B:23:0x004a, B:27:0x0063, B:29:0x006d, B:47:0x00be, B:49:0x00cc, B:51:0x00e0, B:52:0x00e3, B:53:0x00e7, B:40:0x009f, B:42:0x00b3, B:46:0x00bc, B:25:0x005b, B:30:0x0072, B:32:0x007b, B:34:0x008d, B:36:0x0098, B:35:0x0092, B:54:0x00ec, B:55:0x00f3, B:56:0x00f4), top: B:62:0x000b }] */
    public final T zzc() {
        T tZza;
        Object objZza;
        zzdi<zzcr> zzdiVarZza;
        String strZza;
        zzcl zzclVarZza;
        Object objZza2;
        int i = zzi.get();
        if (this.zzj < i) {
            synchronized (this) {
                try {
                    if (this.zzj < i) {
                        if (zzb == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        String str = (String) zzcq.zza(zzb).zza("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                        if (!(str != null && zzcg.zzb.matcher(str).matches())) {
                            if (this.zzf.zzb != null) {
                                zzclVarZza = zzct.zza(zzb, this.zzf.zzb) ? zzch.zza(zzb.getContentResolver(), this.zzf.zzb) : null;
                            } else {
                                zzclVarZza = zzde.zza(zzb, (String) null);
                            }
                            if (zzclVarZza != null && (objZza2 = zzclVarZza.zza(zzb())) != null) {
                                tZza = zza(objZza2);
                            }
                            if (tZza == null) {
                                objZza = zzcq.zza(zzb).zza(zza(this.zzf.zzc));
                                if (objZza != null) {
                                    tZza = zza(objZza);
                                } else {
                                    tZza = null;
                                }
                                if (tZza != null) {
                                    tZza = this.zzh;
                                }
                            }
                            zzdiVarZza = zze.zza();
                            if (zzdiVarZza.zza()) {
                                zzcr zzcrVarZzb = zzdiVarZza.zzb();
                                zzdb zzdbVar = this.zzf;
                                strZza = zzcrVarZzb.zza(zzdbVar.zzb, null, zzdbVar.zzd, this.zzg);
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
                            LogInstrumentation.d("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
                        }
                        tZza = null;
                        if (tZza == null) {
                            objZza = zzcq.zza(zzb).zza(zza(this.zzf.zzc));
                            if (objZza != null) {
                                tZza = zza(objZza);
                            } else {
                                tZza = null;
                            }
                            if (tZza != null) {
                                tZza = this.zzh;
                            }
                        }
                        zzdiVarZza = zze.zza();
                        if (zzdiVarZza.zza()) {
                            zzcr zzcrVarZzb2 = zzdiVarZza.zzb();
                            zzdb zzdbVar2 = this.zzf;
                            strZza = zzcrVarZzb2.zza(zzdbVar2.zzb, null, zzdbVar2.zzd, this.zzg);
                            if (strZza == null) {
                                tZza = this.zzh;
                            } else {
                                tZza = zza((Object) strZza);
                            }
                        }
                        this.zzk = tZza;
                        this.zzj = i;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcv<Long> zzb(zzdb zzdbVar, String str, long j, boolean z) {
        return new zzcx(zzdbVar, str, Long.valueOf(j), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcv<Boolean> zzb(zzdb zzdbVar, String str, boolean z, boolean z2) {
        return new zzda(zzdbVar, str, Boolean.valueOf(z), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcv<Double> zzb(zzdb zzdbVar, String str, double d, boolean z) {
        return new zzcz(zzdbVar, str, Double.valueOf(d), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzcv<String> zzb(zzdb zzdbVar, String str, String str2, boolean z) {
        return new zzdc(zzdbVar, str, str2, true);
    }

    static final /* synthetic */ zzdi zzd() {
        new zzcu();
        return zzcu.zza(zzb);
    }

    /* synthetic */ zzcv(zzdb zzdbVar, String str, Object obj, boolean z, zzcx zzcxVar) {
        this(zzdbVar, str, obj, z);
    }
}
