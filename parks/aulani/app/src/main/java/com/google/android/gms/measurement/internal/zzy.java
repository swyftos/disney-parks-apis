package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzmd;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzy extends zzgx {
    private Boolean zza;
    private zzaa zzb;
    private Boolean zzc;

    zzy(zzgd zzgdVar) {
        super(zzgdVar);
        this.zzb = zzab.zza;
    }

    final void zza(zzaa zzaaVar) {
        this.zzb = zzaaVar;
    }

    public final int zze() {
        return (zzmd.zzb() && zzt().zzd(null, zzaq.zzck) && zzp().zzj() >= 201500) ? 100 : 25;
    }

    public final int zza(String str) {
        return zza(str, zzaq.zzah, 25, 100);
    }

    final int zzb(String str) {
        if (zzmd.zzb() && zzd(null, zzaq.zzcj)) {
            return zza(str, zzaq.zzag, 500, 2000);
        }
        return 500;
    }

    public final int zzc(String str) {
        return zzb(str, zzaq.zzn);
    }

    final int zzd(String str) {
        if (zzmd.zzb() && zzd(null, zzaq.zzcj)) {
            return zza(str, zzaq.zzaf, 25, 100);
        }
        return 25;
    }

    public final long zzf() {
        zzu();
        return 31000L;
    }

    public final boolean zzg() {
        if (this.zzc == null) {
            synchronized (this) {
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
            }
        }
        return this.zzc.booleanValue();
    }

    public final long zza(String str, zzeo<Long> zzeoVar) {
        if (str == null) {
            return zzeoVar.zza(null).longValue();
        }
        String strZza = this.zzb.zza(str, zzeoVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzeoVar.zza(null).longValue();
        }
        try {
            return zzeoVar.zza(Long.valueOf(Long.parseLong(strZza))).longValue();
        } catch (NumberFormatException unused) {
            return zzeoVar.zza(null).longValue();
        }
    }

    public final int zzb(String str, zzeo<Integer> zzeoVar) {
        if (str == null) {
            return zzeoVar.zza(null).intValue();
        }
        String strZza = this.zzb.zza(str, zzeoVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzeoVar.zza(null).intValue();
        }
        try {
            return zzeoVar.zza(Integer.valueOf(Integer.parseInt(strZza))).intValue();
        } catch (NumberFormatException unused) {
            return zzeoVar.zza(null).intValue();
        }
    }

    private final int zza(String str, zzeo<Integer> zzeoVar, int i, int i2) {
        return Math.max(Math.min(zzb(str, zzeoVar), i2), i);
    }

    public final double zzc(String str, zzeo<Double> zzeoVar) {
        if (str == null) {
            return zzeoVar.zza(null).doubleValue();
        }
        String strZza = this.zzb.zza(str, zzeoVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzeoVar.zza(null).doubleValue();
        }
        try {
            return zzeoVar.zza(Double.valueOf(Double.parseDouble(strZza))).doubleValue();
        } catch (NumberFormatException unused) {
            return zzeoVar.zza(null).doubleValue();
        }
    }

    public final boolean zzd(String str, zzeo<Boolean> zzeoVar) {
        if (str == null) {
            return zzeoVar.zza(null).booleanValue();
        }
        String strZza = this.zzb.zza(str, zzeoVar.zza());
        if (TextUtils.isEmpty(strZza)) {
            return zzeoVar.zza(null).booleanValue();
        }
        return zzeoVar.zza(Boolean.valueOf(Boolean.parseBoolean(strZza))).booleanValue();
    }

    public final boolean zze(String str, zzeo<Boolean> zzeoVar) {
        return zzd(str, zzeoVar);
    }

    public final boolean zza(zzeo<Boolean> zzeoVar) {
        return zzd(null, zzeoVar);
    }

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
        boolean z = true;
        if (!zzor.zzb() || !zza(zzaq.zzcb)) {
            return true;
        }
        Boolean boolZze = zze("google_analytics_automatic_screen_reporting_enabled");
        if (boolZze != null && !boolZze.booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static long zzk() {
        return zzaq.zzac.zza(null).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    public final String zza(zzf zzfVar) {
        Uri.Builder builder = new Uri.Builder();
        String strZze = zzfVar.zze();
        if (TextUtils.isEmpty(strZze)) {
            if (zzoe.zzb() && zzt().zzd(zzfVar.zzc(), zzaq.zzbn)) {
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
        builderEncodedAuthority.path(strValueOf.length() != 0 ? "config/app/".concat(strValueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", zzfVar.zzd()).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", String.valueOf(zzf()));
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
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.zzb.zza(str, "gaia_collection_enabled"));
    }

    public final boolean zzh(String str) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.zzb.zza(str, "measurement.event_sampling_enabled"));
    }

    final boolean zzi(String str) {
        return zzd(str, zzaq.zzaj);
    }

    final String zzj(String str) {
        zzeo<String> zzeoVar = zzaq.zzak;
        if (str == null) {
            return zzeoVar.zza(null);
        }
        return zzeoVar.zza(this.zzb.zza(str, zzeoVar.zza()));
    }

    final boolean zzy() {
        if (this.zza == null) {
            Boolean boolZze = zze("app_measurement_lite");
            this.zza = boolZze;
            if (boolZze == null) {
                this.zza = false;
            }
        }
        return this.zza.booleanValue() || !this.zzy.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzex zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzkw zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzfw zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzez zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzfl zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
