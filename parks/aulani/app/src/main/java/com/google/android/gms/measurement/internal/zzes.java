package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleServices;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzpu;
import com.google.android.gms.internal.measurement.zzqa;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzes extends zzg {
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

    zzes(zzgd zzgdVar, long j) {
        super(zzgdVar);
        this.zzg = j;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zzz() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0280  */
    /* JADX WARN: Code duplicated, block: B:104:0x028e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0298  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:112:0x02af  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ab A[SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:66:0x01c7 A[Catch: IllegalStateException -> 0x024a, TryCatch #2 {IllegalStateException -> 0x024a, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:67:0x01cb, B:71:0x01d4, B:74:0x01de, B:76:0x01ea, B:80:0x0201, B:82:0x0209, B:89:0x022d, B:91:0x0241, B:93:0x0246, B:92:0x0244, B:84:0x020f, B:85:0x0216, B:87:0x021c, B:66:0x01c7), top: B:120:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:85:0x0216 A[Catch: IllegalStateException -> 0x024a, TryCatch #2 {IllegalStateException -> 0x024a, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:67:0x01cb, B:71:0x01d4, B:74:0x01de, B:76:0x01ea, B:80:0x0201, B:82:0x0209, B:89:0x022d, B:91:0x0241, B:93:0x0246, B:92:0x0244, B:84:0x020f, B:85:0x0216, B:87:0x021c, B:66:0x01c7), top: B:120:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:87:0x021c A[Catch: IllegalStateException -> 0x024a, TryCatch #2 {IllegalStateException -> 0x024a, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:67:0x01cb, B:71:0x01d4, B:74:0x01de, B:76:0x01ea, B:80:0x0201, B:82:0x0209, B:89:0x022d, B:91:0x0241, B:93:0x0246, B:92:0x0244, B:84:0x020f, B:85:0x0216, B:87:0x021c, B:66:0x01c7), top: B:120:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:89:0x022d A[Catch: IllegalStateException -> 0x024a, TryCatch #2 {IllegalStateException -> 0x024a, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:67:0x01cb, B:71:0x01d4, B:74:0x01de, B:76:0x01ea, B:80:0x0201, B:82:0x0209, B:89:0x022d, B:91:0x0241, B:93:0x0246, B:92:0x0244, B:84:0x020f, B:85:0x0216, B:87:0x021c, B:66:0x01c7), top: B:120:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0241 A[Catch: IllegalStateException -> 0x024a, TryCatch #2 {IllegalStateException -> 0x024a, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:67:0x01cb, B:71:0x01d4, B:74:0x01de, B:76:0x01ea, B:80:0x0201, B:82:0x0209, B:89:0x022d, B:91:0x0241, B:93:0x0246, B:92:0x0244, B:84:0x020f, B:85:0x0216, B:87:0x021c, B:66:0x01c7), top: B:120:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0244 A[Catch: IllegalStateException -> 0x024a, TryCatch #2 {IllegalStateException -> 0x024a, blocks: (B:61:0x01aa, B:63:0x01b0, B:65:0x01bc, B:67:0x01cb, B:71:0x01d4, B:74:0x01de, B:76:0x01ea, B:80:0x0201, B:82:0x0209, B:89:0x022d, B:91:0x0241, B:93:0x0246, B:92:0x0244, B:84:0x020f, B:85:0x0216, B:87:0x021c, B:66:0x01c7), top: B:120:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:99:0x026b  */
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
        String installerPackageName = AnalyticsConstants.UNKNOWN;
        String str5 = "Unknown";
        int i = Integer.MIN_VALUE;
        try {
            if (packageManager == null) {
                zzr().zzf().zza("PackageManager is null, app identity information might be inaccurate. appId", zzez.zza(packageName));
            } else {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    zzr().zzf().zza("Error retrieving app installer package name. appId", zzez.zza(packageName));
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
                            zzr().zzf().zza("Error retrieving package info. appId, appName", zzez.zza(packageName), str5);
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
                if (!zzpu.zzb() && zzt().zza(zzaq.zzcp)) {
                    googleAppId = zzil.zza(zzn(), "google_app_id");
                } else {
                    googleAppId = GoogleServices.getGoogleAppId();
                }
                if (TextUtils.isEmpty(googleAppId)) {
                    str2 = "";
                } else {
                    str2 = googleAppId;
                }
                this.zzj = str2;
                if (!zzoe.zzb() && zzt().zza(zzaq.zzbn)) {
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
                    zzfb zzfbVarZzx = zzr().zzx();
                    String str6 = this.zza;
                    if (TextUtils.isEmpty(this.zzj)) {
                        str3 = this.zzk;
                    } else {
                        str3 = this.zzj;
                    }
                    zzfbVarZzx.zza("App measurement enabled for app package, google app id", str6, str3);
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
            if (!zzpu.zzb()) {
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
            if (!zzoe.zzb()) {
                if (!TextUtils.isEmpty(googleAppId)) {
                    this.zzk = new StringResourceValueReader(zzn()).getString("admob_app_id");
                }
            } else if (!TextUtils.isEmpty(googleAppId)) {
                this.zzk = new StringResourceValueReader(zzn()).getString("admob_app_id");
            }
            if (z2) {
                zzfb zzfbVarZzx2 = zzr().zzx();
                String str7 = this.zza;
                if (TextUtils.isEmpty(this.zzj)) {
                    str3 = this.zzk;
                } else {
                    str3 = this.zzj;
                }
                zzfbVarZzx2.zza("App measurement enabled for app package, google app id", str7, str3);
            }
        } catch (IllegalStateException e) {
            zzr().zzf().zza("Fetching Google App Id failed with exception. appId", zzez.zza(packageName), e);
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
        zzgd zzgdVar = this.zzy;
        Long lValueOf = Long.valueOf(zzgdVar.zzc().zzh.zza());
        if (lValueOf.longValue() == 0) {
            jMin = zzgdVar.zza;
        } else {
            jMin = Math.min(zzgdVar.zza, lValueOf.longValue());
        }
        int iZzag = zzag();
        boolean zBooleanValue = zzt().zzi().booleanValue();
        zzy zzyVarZzt = zzt();
        zzyVarZzt.zzb();
        Boolean boolZze = zzyVarZzt.zze("google_analytics_ssaid_collection_enabled");
        boolean zBooleanValue2 = Boolean.valueOf(boolZze == null || boolZze.booleanValue()).booleanValue();
        zzfl zzflVarZzs = zzs();
        zzflVarZzs.zzd();
        long j2 = jMin;
        boolean z2 = zzflVarZzs.zzg().getBoolean("deferred_analytics_collection", false);
        String strZzad = zzad();
        Boolean boolZze2 = zzt().zze("google_analytics_default_allow_ad_personalization_signals");
        return new zzn(strZzab, strZzac, str2, jZzaf, str3, jZzf, j, str, zZzab, z, strZzai, 0L, j2, iZzag, zBooleanValue, zBooleanValue2, z2, strZzad, boolZze2 == null ? null : Boolean.valueOf(!boolZze2.booleanValue()), this.zzg, zzt().zza(zzaq.zzbb) ? this.zzh : null, (zzoe.zzb() && zzt().zza(zzaq.zzbn)) ? zzae() : null);
    }

    private final String zzai() {
        if (zzqa.zzb() && zzt().zza(zzaq.zzbq)) {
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
                    return (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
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

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzhh zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzes zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzis zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzin zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzev zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzjw zzk() {
        return super.zzk();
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
