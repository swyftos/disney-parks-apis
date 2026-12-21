package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleServices;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.measurement.zzlm;
import com.google.android.gms.internal.measurement.zznb;
import com.google.android.gms.internal.measurement.zznh;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzer extends zzg {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private long zzg;
    private List<String> zzh;
    private int zzi;
    private String zzj;
    private String zzk;
    private String zzl;

    zzer(zzfy zzfyVar, long j) {
        super(zzfyVar);
        this.zzg = j;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zzz() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0272  */
    /* JADX WARN: Code duplicated, block: B:102:0x0281  */
    /* JADX WARN: Code duplicated, block: B:104:0x0287  */
    /* JADX WARN: Code duplicated, block: B:105:0x0295  */
    /* JADX WARN: Code duplicated, block: B:108:0x029f  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0124  */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0178  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:57:0x0196  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf A[Catch: IllegalStateException -> 0x01cc, TryCatch #2 {IllegalStateException -> 0x01cc, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:69:0x01d3, B:73:0x01dc, B:76:0x01e6, B:78:0x01f2, B:82:0x0209, B:84:0x0211, B:91:0x0235, B:93:0x0249, B:95:0x024e, B:94:0x024c, B:86:0x0217, B:87:0x021e, B:89:0x0224, B:68:0x01cf), top: B:121:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01db  */
    /* JADX WARN: Code duplicated, block: B:87:0x021e A[Catch: IllegalStateException -> 0x01cc, TryCatch #2 {IllegalStateException -> 0x01cc, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:69:0x01d3, B:73:0x01dc, B:76:0x01e6, B:78:0x01f2, B:82:0x0209, B:84:0x0211, B:91:0x0235, B:93:0x0249, B:95:0x024e, B:94:0x024c, B:86:0x0217, B:87:0x021e, B:89:0x0224, B:68:0x01cf), top: B:121:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0224 A[Catch: IllegalStateException -> 0x01cc, TryCatch #2 {IllegalStateException -> 0x01cc, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:69:0x01d3, B:73:0x01dc, B:76:0x01e6, B:78:0x01f2, B:82:0x0209, B:84:0x0211, B:91:0x0235, B:93:0x0249, B:95:0x024e, B:94:0x024c, B:86:0x0217, B:87:0x021e, B:89:0x0224, B:68:0x01cf), top: B:121:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0235 A[Catch: IllegalStateException -> 0x01cc, TryCatch #2 {IllegalStateException -> 0x01cc, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:69:0x01d3, B:73:0x01dc, B:76:0x01e6, B:78:0x01f2, B:82:0x0209, B:84:0x0211, B:91:0x0235, B:93:0x0249, B:95:0x024e, B:94:0x024c, B:86:0x0217, B:87:0x021e, B:89:0x0224, B:68:0x01cf), top: B:121:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0249 A[Catch: IllegalStateException -> 0x01cc, TryCatch #2 {IllegalStateException -> 0x01cc, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:69:0x01d3, B:73:0x01dc, B:76:0x01e6, B:78:0x01f2, B:82:0x0209, B:84:0x0211, B:91:0x0235, B:93:0x0249, B:95:0x024e, B:94:0x024c, B:86:0x0217, B:87:0x021e, B:89:0x0224, B:68:0x01cf), top: B:121:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:94:0x024c A[Catch: IllegalStateException -> 0x01cc, TryCatch #2 {IllegalStateException -> 0x01cc, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:69:0x01d3, B:73:0x01dc, B:76:0x01e6, B:78:0x01f2, B:82:0x0209, B:84:0x0211, B:91:0x0235, B:93:0x0249, B:95:0x024e, B:94:0x024c, B:86:0x0217, B:87:0x021e, B:89:0x0224, B:68:0x01cf), top: B:121:0x01aa }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.measurement.internal.zzg
    protected final void zzaa() {
        String str;
        String string;
        Status statusInitialize;
        char c;
        char c2;
        boolean z;
        boolean z2;
        List<String> listZzf;
        Iterator<String> it;
        String googleAppId;
        String str2;
        String str3;
        int iZzac;
        String packageName = zzn().getPackageName();
        PackageManager packageManager = zzn().getPackageManager();
        String str4 = "";
        String installerPackageName = AnalyticsConstants.UNKNOWN_SELFSERVICE_TYPE;
        String str5 = "Unknown";
        int i = Integer.MIN_VALUE;
        try {
            if (packageManager == null) {
                zzr().zzf().zza("PackageManager is null, app identity information might be inaccurate. appId", zzeu.zza(packageName));
            } else {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    zzr().zzf().zza("Error retrieving app installer package name. appId", zzeu.zza(packageName));
                }
                if (installerPackageName == null) {
                    installerPackageName = "manual_install";
                } else if ("com.android.vending".equals(installerPackageName)) {
                    installerPackageName = "";
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(zzn().getPackageName(), 0);
                    if (packageInfo != null) {
                        CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                        try {
                            str5 = packageInfo.versionName;
                            i = packageInfo.versionCode;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            str = str5;
                            str5 = string;
                            zzr().zzf().zza("Error retrieving package info. appId, appName", zzeu.zza(packageName), str5);
                            string = str5;
                            str5 = str;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = "Unknown";
                }
                this.zza = packageName;
                this.zzd = installerPackageName;
                this.zzb = str5;
                this.zzc = i;
                this.zze = string;
                this.zzf = 0L;
                zzu();
                statusInitialize = GoogleServices.initialize(zzn());
                if (statusInitialize == null && statusInitialize.isSuccess()) {
                    c = true;
                } else {
                    c = false;
                }
                if (TextUtils.isEmpty(this.zzy.zzo()) && "am".equals(this.zzy.zzp())) {
                    c2 = true;
                } else {
                    c2 = false;
                }
                z = c | c2;
                if (!z) {
                    if (statusInitialize == null) {
                        zzr().zzg().zza("GoogleService failed to initialize (no status)");
                    } else {
                        zzr().zzg().zza("GoogleService failed to initialize, status", Integer.valueOf(statusInitialize.getStatusCode()), statusInitialize.getStatusMessage());
                    }
                }
                if (z) {
                    iZzac = this.zzy.zzac();
                    switch (iZzac) {
                        case 0:
                            zzr().zzx().zza("App measurement collection enabled");
                            break;
                        case 1:
                            zzr().zzv().zza("App measurement deactivated via the manifest");
                            break;
                        case 2:
                            zzr().zzx().zza("App measurement deactivated via the init parameters");
                            break;
                        case 3:
                            zzr().zzv().zza("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                            break;
                        case 4:
                            zzr().zzv().zza("App measurement disabled via the manifest");
                            break;
                        case 5:
                            zzr().zzx().zza("App measurement disabled via the init parameters");
                            break;
                        case 6:
                            zzr().zzk().zza("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                            break;
                        case 7:
                            zzr().zzv().zza("App measurement disabled via the global data collection setting");
                            break;
                        default:
                            zzr().zzv().zza("App measurement disabled");
                            zzr().zzg().zza("Invalid scion state in identity");
                            break;
                    }
                    z2 = iZzac == 0;
                }
                this.zzj = "";
                this.zzk = "";
                this.zzl = "";
                zzu();
                if (c2 != false) {
                    this.zzk = this.zzy.zzo();
                }
                if (!zznb.zzb() && zzt().zza(zzaq.zzcp)) {
                    googleAppId = new StringResourceValueReader(zzn()).getString("google_app_id");
                } else {
                    googleAppId = GoogleServices.getGoogleAppId();
                }
                if (TextUtils.isEmpty(googleAppId)) {
                    str2 = "";
                } else {
                    str2 = googleAppId;
                }
                this.zzj = str2;
                if (!zzlm.zzb() && zzt().zza(zzaq.zzbn)) {
                    StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(zzn());
                    String string2 = stringResourceValueReader.getString("ga_app_id");
                    if (!TextUtils.isEmpty(string2)) {
                        str4 = string2;
                    }
                    this.zzl = str4;
                    if (!TextUtils.isEmpty(googleAppId) || !TextUtils.isEmpty(string2)) {
                        this.zzk = stringResourceValueReader.getString("admob_app_id");
                    }
                } else if (!TextUtils.isEmpty(googleAppId)) {
                    this.zzk = new StringResourceValueReader(zzn()).getString("admob_app_id");
                }
                if (z2) {
                    zzew zzewVarZzx = zzr().zzx();
                    String str6 = this.zza;
                    if (TextUtils.isEmpty(this.zzj)) {
                        str3 = this.zzk;
                    } else {
                        str3 = this.zzj;
                    }
                    zzewVarZzx.zza("App measurement enabled for app package, google app id", str6, str3);
                }
                this.zzh = null;
                if (zzt().zza(zzaq.zzbb)) {
                    zzu();
                    listZzf = zzt().zzf("analytics.safelisted_events");
                    if (listZzf == null) {
                        if (listZzf.size() == 0) {
                            zzr().zzk().zza("Safelisted event list is empty. Ignoring");
                        } else {
                            it = listZzf.iterator();
                            do {
                                if (it.hasNext()) {
                                    this.zzh = listZzf;
                                }
                            } while (zzp().zzb("safelisted event", it.next()));
                        }
                    } else {
                        this.zzh = listZzf;
                    }
                }
                if (packageManager != null) {
                    this.zzi = InstantApps.isInstantApp(zzn()) ? 1 : 0;
                } else {
                    this.zzi = 0;
                }
            }
            if (!zznb.zzb()) {
                googleAppId = GoogleServices.getGoogleAppId();
            } else {
                googleAppId = GoogleServices.getGoogleAppId();
            }
            if (TextUtils.isEmpty(googleAppId)) {
                str2 = "";
            } else {
                str2 = googleAppId;
            }
            this.zzj = str2;
            if (!zzlm.zzb()) {
                if (!TextUtils.isEmpty(googleAppId)) {
                    this.zzk = new StringResourceValueReader(zzn()).getString("admob_app_id");
                }
            } else if (!TextUtils.isEmpty(googleAppId)) {
                this.zzk = new StringResourceValueReader(zzn()).getString("admob_app_id");
            }
            if (z2) {
                zzew zzewVarZzx2 = zzr().zzx();
                String str7 = this.zza;
                if (TextUtils.isEmpty(this.zzj)) {
                    str3 = this.zzk;
                } else {
                    str3 = this.zzj;
                }
                zzewVarZzx2.zza("App measurement enabled for app package, google app id", str7, str3);
            }
        } catch (IllegalStateException e) {
            zzr().zzf().zza("Fetching Google App Id failed with exception. appId", zzeu.zza(packageName), e);
        }
        string = "Unknown";
        this.zza = packageName;
        this.zzd = installerPackageName;
        this.zzb = str5;
        this.zzc = i;
        this.zze = string;
        this.zzf = 0L;
        zzu();
        statusInitialize = GoogleServices.initialize(zzn());
        if (statusInitialize == null) {
            c = false;
        } else {
            c = false;
        }
        if (TextUtils.isEmpty(this.zzy.zzo())) {
            c2 = false;
        } else {
            c2 = false;
        }
        z = c | c2;
        if (!z) {
            if (statusInitialize == null) {
                zzr().zzg().zza("GoogleService failed to initialize (no status)");
            } else {
                zzr().zzg().zza("GoogleService failed to initialize, status", Integer.valueOf(statusInitialize.getStatusCode()), statusInitialize.getStatusMessage());
            }
        }
        if (z) {
            iZzac = this.zzy.zzac();
            switch (iZzac) {
                case 0:
                    zzr().zzx().zza("App measurement collection enabled");
                    break;
                case 1:
                    zzr().zzv().zza("App measurement deactivated via the manifest");
                    break;
                case 2:
                    zzr().zzx().zza("App measurement deactivated via the init parameters");
                    break;
                case 3:
                    zzr().zzv().zza("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                    break;
                case 4:
                    zzr().zzv().zza("App measurement disabled via the manifest");
                    break;
                case 5:
                    zzr().zzx().zza("App measurement disabled via the init parameters");
                    break;
                case 6:
                    zzr().zzk().zza("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                    break;
                case 7:
                    zzr().zzv().zza("App measurement disabled via the global data collection setting");
                    break;
                default:
                    zzr().zzv().zza("App measurement disabled");
                    zzr().zzg().zza("Invalid scion state in identity");
                    break;
            }
            if (iZzac == 0) {
            }
        }
        this.zzj = "";
        this.zzk = "";
        this.zzl = "";
        zzu();
        if (c2 != false) {
            this.zzk = this.zzy.zzo();
        }
        this.zzh = null;
        if (zzt().zza(zzaq.zzbb)) {
            zzu();
            listZzf = zzt().zzf("analytics.safelisted_events");
            if (listZzf == null) {
                if (listZzf.size() == 0) {
                    zzr().zzk().zza("Safelisted event list is empty. Ignoring");
                } else {
                    it = listZzf.iterator();
                    do {
                        if (it.hasNext()) {
                            this.zzh = listZzf;
                        }
                    } while (zzp().zzb("safelisted event", it.next()));
                }
            } else {
                this.zzh = listZzf;
            }
        }
        if (packageManager != null) {
            this.zzi = InstantApps.isInstantApp(zzn()) ? 1 : 0;
        } else {
            this.zzi = 0;
        }
    }

    final zzn zza(String str) {
        long jMin;
        zzd();
        zzb();
        String strZzab = zzab();
        String strZzac = zzac();
        zzw();
        String str2 = this.zzb;
        long jZzaf = zzaf();
        zzw();
        String str3 = this.zzd;
        long jZzf = zzt().zzf();
        zzw();
        zzd();
        if (this.zzf == 0) {
            this.zzf = this.zzy.zzi().zza(zzn(), zzn().getPackageName());
        }
        long j = this.zzf;
        boolean zZzab = this.zzy.zzab();
        boolean z = !zzs().zzq;
        zzd();
        zzb();
        String strZzai = !this.zzy.zzab() ? null : zzai();
        zzfy zzfyVar = this.zzy;
        long jZza = zzfyVar.zzc().zzh.zza();
        if (jZza == 0) {
            jMin = zzfyVar.zza;
        } else {
            jMin = Math.min(zzfyVar.zza, jZza);
        }
        int iZzag = zzag();
        boolean zBooleanValue = zzt().zzi().booleanValue();
        zzy zzyVarZzt = zzt();
        zzyVarZzt.zzb();
        Boolean boolZze = zzyVarZzt.zze("google_analytics_ssaid_collection_enabled");
        boolean z2 = boolZze == null || boolZze.booleanValue();
        long j2 = jMin;
        zzfg zzfgVarZzs = zzs();
        zzfgVarZzs.zzd();
        boolean z3 = zzfgVarZzs.zzg().getBoolean("deferred_analytics_collection", false);
        String strZzad = zzad();
        Boolean boolZze2 = zzt().zze("google_analytics_default_allow_ad_personalization_signals");
        return new zzn(strZzab, strZzac, str2, jZzaf, str3, jZzf, j, str, zZzab, z, strZzai, 0L, j2, iZzag, zBooleanValue, z2, z3, strZzad, boolZze2 == null ? null : Boolean.valueOf(!boolZze2.booleanValue()), this.zzg, zzt().zza(zzaq.zzbb) ? this.zzh : null, (zzlm.zzb() && zzt().zza(zzaq.zzbn)) ? zzae() : null);
    }

    @VisibleForTesting
    private final String zzai() {
        if (zznh.zzb() && zzt().zza(zzaq.zzbq)) {
            zzr().zzx().zza("Disabled IID for tests.");
            return null;
        }
        try {
            Class<?> clsLoadClass = zzn().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            if (clsLoadClass == null) {
                return null;
            }
            try {
                Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, zzn());
                if (objInvoke == null) {
                    return null;
                }
                try {
                    return (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                } catch (Exception unused) {
                    zzr().zzk().zza("Failed to retrieve Firebase Instance Id");
                    return null;
                }
            } catch (Exception unused2) {
                zzr().zzj().zza("Failed to obtain Firebase Analytics instance");
                return null;
            }
        } catch (ClassNotFoundException unused3) {
        }
    }

    final String zzab() {
        zzw();
        return this.zza;
    }

    final String zzac() {
        zzw();
        return this.zzj;
    }

    final String zzad() {
        zzw();
        return this.zzk;
    }

    final String zzae() {
        zzw();
        return this.zzl;
    }

    final int zzaf() {
        zzw();
        return this.zzc;
    }

    final int zzag() {
        zzw();
        return this.zzi;
    }

    final List<String> zzah() {
        return this.zzh;
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzhc zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzer zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzir zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzii zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzeq zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzjv zzk() {
        return super.zzk();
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
