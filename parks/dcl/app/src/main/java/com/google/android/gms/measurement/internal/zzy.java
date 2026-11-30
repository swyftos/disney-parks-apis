package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzlm;
import com.google.android.gms.internal.measurement.zzmd;
import com.newrelic.agent.android.tracing.ActivityTrace;
import com.twilio.voice.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzy extends zzgs {
    private Boolean zza;
    private zzaa zzb;
    private Boolean zzc;

    zzy(zzfy zzfyVar) {
        super(zzfyVar);
        this.zzb = zzab.zza;
    }

    final void zza(zzaa zzaaVar) {
        this.zzb = zzaaVar;
    }

    public final int zze() {
        return (com.google.android.gms.internal.measurement.zzjq.zzb() && zzt().zzd(null, zzaq.zzck) && zzp().zzj() >= 201500) ? 100 : 25;
    }

    public final int zza(String str) {
        return zza(str, zzaq.zzah, 25, 100);
    }

    final int zzb(String str) {
        if (com.google.android.gms.internal.measurement.zzjq.zzb() && zzd(null, zzaq.zzcj)) {
            return zza(str, zzaq.zzag, 500, ActivityTrace.MAX_TRACES);
        }
        return 500;
    }

    public final int zzc(String str) {
        return zzb(str, zzaq.zzn);
    }

    final int zzd(String str) {
        if (com.google.android.gms.internal.measurement.zzjq.zzb() && zzd(null, zzaq.zzcj)) {
            return zza(str, zzaq.zzaf, 25, 100);
        }
        return 25;
    }

    public final long zzf() {
        zzu();
        return 29000L;
    }

    public final boolean zzg() {
        if (this.zzc == null) {
            synchronized (this) {
                try {
                    if (this.zzc == null) {
                        ApplicationInfo applicationInfo = zzn().getApplicationInfo();
                        String myProcessName = ProcessUtils.getMyProcessName();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            this.zzc = Boolean.valueOf(str != null && str.equals(myProcessName));
                        }
                        if (this.zzc == null) {
                            this.zzc = Boolean.TRUE;
                            zzr().zzf().zza("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzc.booleanValue();
    }

    public final long zza(String str, zzen<Long> zzenVar) {
        if (str == null) {
            return zzenVar.zza(null).longValue();
        }
        String strZza = this.zzb.zza(str, zzenVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzenVar.zza(null).longValue();
        }
        try {
            return zzenVar.zza(Long.valueOf(Long.parseLong(strZza))).longValue();
        } catch (NumberFormatException unused) {
            return zzenVar.zza(null).longValue();
        }
    }

    public final int zzb(String str, zzen<Integer> zzenVar) {
        if (str == null) {
            return zzenVar.zza(null).intValue();
        }
        String strZza = this.zzb.zza(str, zzenVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzenVar.zza(null).intValue();
        }
        try {
            return zzenVar.zza(Integer.valueOf(Integer.parseInt(strZza))).intValue();
        } catch (NumberFormatException unused) {
            return zzenVar.zza(null).intValue();
        }
    }

    private final int zza(String str, zzen<Integer> zzenVar, int i, int i2) {
        return Math.max(Math.min(zzb(str, zzenVar), i2), i);
    }

    public final double zzc(String str, zzen<Double> zzenVar) {
        if (str == null) {
            return zzenVar.zza(null).doubleValue();
        }
        String strZza = this.zzb.zza(str, zzenVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzenVar.zza(null).doubleValue();
        }
        try {
            return zzenVar.zza(Double.valueOf(Double.parseDouble(strZza))).doubleValue();
        } catch (NumberFormatException unused) {
            return zzenVar.zza(null).doubleValue();
        }
    }

    public final boolean zzd(String str, zzen<Boolean> zzenVar) {
        if (str == null) {
            return zzenVar.zza(null).booleanValue();
        }
        String strZza = this.zzb.zza(str, zzenVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzenVar.zza(null).booleanValue();
        }
        return zzenVar.zza(Boolean.valueOf(Boolean.parseBoolean(strZza))).booleanValue();
    }

    public final boolean zze(String str, zzen<Boolean> zzenVar) {
        return zzd(str, zzenVar);
    }

    public final boolean zza(zzen<Boolean> zzenVar) {
        return zzd(null, zzenVar);
    }

    @VisibleForTesting
    private final Bundle zzz() {
        try {
            if (zzn().getPackageManager() == null) {
                zzr().zzf().zza("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(zzn()).getApplicationInfo(zzn().getPackageName(), 128);
            if (applicationInfo == null) {
                zzr().zzf().zza("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e) {
            zzr().zzf().zza("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    @VisibleForTesting
    final Boolean zze(String str) {
        Preconditions.checkNotEmpty(str);
        Bundle bundleZzz = zzz();
        if (bundleZzz == null) {
            zzr().zzf().zza("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleZzz.containsKey(str)) {
            return Boolean.valueOf(bundleZzz.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: NotFoundException -> 0x0043, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0043, blocks: (B:12:0x002b, B:15:0x003e), top: B:20:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @VisibleForTesting
    final List<String> zzf(String str) {
        Integer numValueOf;
        String[] stringArray;
        Preconditions.checkNotEmpty(str);
        Bundle bundleZzz = zzz();
        if (bundleZzz == null) {
            zzr().zzf().zza("Failed to load metadata: Metadata bundle is null");
        } else {
            if (bundleZzz.containsKey(str)) {
                numValueOf = Integer.valueOf(bundleZzz.getInt(str));
            }
            if (numValueOf == null) {
                return null;
            }
            try {
                stringArray = zzn().getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    return null;
                }
                return Arrays.asList(stringArray);
            } catch (Resources.NotFoundException e) {
                zzr().zzf().zza("Failed to load string array from metadata: resource not found", e);
                return null;
            }
        }
        numValueOf = null;
        if (numValueOf == null) {
            return null;
        }
        stringArray = zzn().getResources().getStringArray(numValueOf.intValue());
        if (stringArray == null) {
            return null;
        }
        return Arrays.asList(stringArray);
    }

    public final boolean zzh() {
        zzu();
        Boolean boolZze = zze("firebase_analytics_collection_deactivated");
        return boolZze != null && boolZze.booleanValue();
    }

    public final Boolean zzi() {
        zzb();
        Boolean boolZze = zze("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(boolZze == null || boolZze.booleanValue());
    }

    public final Boolean zzj() {
        zzb();
        if (!zzmd.zzb() || !zza(zzaq.zzcb)) {
            return Boolean.TRUE;
        }
        Boolean boolZze = zze("google_analytics_automatic_screen_reporting_enabled");
        return Boolean.valueOf(boolZze == null || boolZze.booleanValue());
    }

    public static long zzk() {
        return zzaq.zzac.zza(null).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    public final String zza(zzf zzfVar) {
        Uri.Builder builder = new Uri.Builder();
        String strZze = zzfVar.zze();
        if (TextUtils.isEmpty(strZze)) {
            if (zzlm.zzb() && zzt().zzd(zzfVar.zzc(), zzaq.zzbn)) {
                strZze = zzfVar.zzg();
                if (TextUtils.isEmpty(strZze)) {
                    strZze = zzfVar.zzf();
                }
            } else {
                strZze = zzfVar.zzf();
            }
        }
        Uri.Builder builderEncodedAuthority = builder.scheme(zzaq.zzd.zza(null)).encodedAuthority(zzaq.zze.zza(null));
        String strValueOf = String.valueOf(strZze);
        builderEncodedAuthority.path(strValueOf.length() != 0 ? "config/app/".concat(strValueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", zzfVar.zzd()).appendQueryParameter("platform", Constants.PLATFORM_ANDROID).appendQueryParameter("gmp_version", String.valueOf(zzf()));
        return builder.build().toString();
    }

    public static long zzv() {
        return zzaq.zzc.zza(null).longValue();
    }

    public final String zzw() {
        return zza("debug.firebase.analytics.app", "");
    }

    public final String zzx() {
        return zza("debug.deferred.deeplink", "");
    }

    private final String zza(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e) {
            zzr().zzf().zza("Could not find SystemProperties class", e);
            return str2;
        } catch (IllegalAccessException e2) {
            zzr().zzf().zza("Could not access SystemProperties.get()", e2);
            return str2;
        } catch (NoSuchMethodException e3) {
            zzr().zzf().zza("Could not find SystemProperties.get() method", e3);
            return str2;
        } catch (InvocationTargetException e4) {
            zzr().zzf().zza("SystemProperties.get() threw an exception", e4);
            return str2;
        }
    }

    public final boolean zzg(String str) {
        return "1".equals(this.zzb.zza(str, "gaia_collection_enabled"));
    }

    public final boolean zzh(String str) {
        return "1".equals(this.zzb.zza(str, "measurement.event_sampling_enabled"));
    }

    final boolean zzi(String str) {
        return zzd(str, zzaq.zzaj);
    }

    final String zzj(String str) {
        zzen<String> zzenVar = zzaq.zzak;
        if (str == null) {
            return zzenVar.zza(null);
        }
        return zzenVar.zza(this.zzb.zza(str, zzenVar.zza()));
    }

    final boolean zzy() {
        if (this.zza == null) {
            Boolean boolZze = zze("app_measurement_lite");
            this.zza = boolZze;
            if (boolZze == null) {
                this.zza = Boolean.FALSE;
            }
        }
        return this.zza.booleanValue() || !this.zzy.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzes zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzkr zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzfv zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzeu zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzfg zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
