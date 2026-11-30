package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.api.internal.GoogleServices;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzmv;
import com.google.android.gms.internal.measurement.zzof;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class zzgd implements zzgz {
    private static volatile zzgd zzb;
    final long zza;
    private Boolean zzaa;
    private long zzab;
    private volatile Boolean zzac;
    private Boolean zzad;
    private Boolean zzae;
    private int zzaf;
    private final Context zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final boolean zzg;
    private final zzx zzh;
    private final zzy zzi;
    private final zzfl zzj;
    private final zzez zzk;
    private final zzfw zzl;
    private final zzjw zzm;
    private final zzkw zzn;
    private final zzex zzo;
    private final Clock zzp;
    private final zzin zzq;
    private final zzhh zzr;
    private final zza zzs;
    private final zzie zzt;
    private zzev zzu;
    private zzis zzv;
    private zzai zzw;
    private zzes zzx;
    private zzfq zzy;
    private boolean zzz = false;
    private AtomicInteger zzag = new AtomicInteger(0);

    private zzgd(zzhe zzheVar) {
        boolean z = false;
        Preconditions.checkNotNull(zzheVar);
        zzx zzxVar = new zzx(zzheVar.zza);
        this.zzh = zzxVar;
        zzep.zza = zzxVar;
        Context context = zzheVar.zza;
        this.zzc = context;
        this.zzd = zzheVar.zzb;
        this.zze = zzheVar.zzc;
        this.zzf = zzheVar.zzd;
        this.zzg = zzheVar.zzh;
        this.zzac = zzheVar.zze;
        com.google.android.gms.internal.measurement.zzae zzaeVar = zzheVar.zzg;
        if (zzaeVar != null && zzaeVar.zzg != null) {
            Object obj = zzaeVar.zzg.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.zzad = (Boolean) obj;
            }
            Object obj2 = zzaeVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.zzae = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.zzcw.zza(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.zzp = defaultClock;
        this.zza = zzheVar.zzi != null ? zzheVar.zzi.longValue() : defaultClock.currentTimeMillis();
        this.zzi = new zzy(this);
        zzfl zzflVar = new zzfl(this);
        zzflVar.zzab();
        this.zzj = zzflVar;
        zzez zzezVar = new zzez(this);
        zzezVar.zzab();
        this.zzk = zzezVar;
        zzkw zzkwVar = new zzkw(this);
        zzkwVar.zzab();
        this.zzn = zzkwVar;
        zzex zzexVar = new zzex(this);
        zzexVar.zzab();
        this.zzo = zzexVar;
        this.zzs = new zza(this);
        zzin zzinVar = new zzin(this);
        zzinVar.zzx();
        this.zzq = zzinVar;
        zzhh zzhhVar = new zzhh(this);
        zzhhVar.zzx();
        this.zzr = zzhhVar;
        zzjw zzjwVar = new zzjw(this);
        zzjwVar.zzx();
        this.zzm = zzjwVar;
        zzie zzieVar = new zzie(this);
        zzieVar.zzab();
        this.zzt = zzieVar;
        zzfw zzfwVar = new zzfw(this);
        zzfwVar.zzab();
        this.zzl = zzfwVar;
        if (zzheVar.zzg != null && zzheVar.zzg.zzb != 0) {
            z = true;
        }
        if (context.getApplicationContext() instanceof Application) {
            zzhh zzhhVarZzh = zzh();
            if (zzhhVarZzh.zzn().getApplicationContext() instanceof Application) {
                Application application = (Application) zzhhVarZzh.zzn().getApplicationContext();
                if (zzhhVarZzh.zza == null) {
                    zzhhVarZzh.zza = new zzid(zzhhVarZzh, null);
                }
                if (!z) {
                    application.unregisterActivityLifecycleCallbacks(zzhhVarZzh.zza);
                    application.registerActivityLifecycleCallbacks(zzhhVarZzh.zza);
                    zzhhVarZzh.zzr().zzx().zza("Registered activity lifecycle callback");
                }
            }
        } else {
            zzr().zzi().zza("Application context is not an Application");
        }
        zzfwVar.zza(new zzgf(this, zzheVar));
    }

    final void zzad() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzhe zzheVar) {
        String strConcat;
        zzfb zzfbVarZzv;
        zzq().zzd();
        zzai zzaiVar = new zzai(this);
        zzaiVar.zzab();
        this.zzw = zzaiVar;
        zzes zzesVar = new zzes(this, zzheVar.zzf);
        zzesVar.zzx();
        this.zzx = zzesVar;
        zzev zzevVar = new zzev(this);
        zzevVar.zzx();
        this.zzu = zzevVar;
        zzis zzisVar = new zzis(this);
        zzisVar.zzx();
        this.zzv = zzisVar;
        this.zzn.zzac();
        this.zzj.zzac();
        this.zzy = new zzfq(this);
        this.zzx.zzy();
        zzr().zzv().zza("App measurement initialized, version", Long.valueOf(this.zzi.zzf()));
        zzr().zzv().zza("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strZzab = zzesVar.zzab();
        if (TextUtils.isEmpty(this.zzd)) {
            if (zzi().zzf(strZzab)) {
                zzfbVarZzv = zzr().zzv();
                strConcat = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
            } else {
                zzfb zzfbVarZzv2 = zzr().zzv();
                String strValueOf = String.valueOf(strZzab);
                strConcat = strValueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(strValueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ");
                zzfbVarZzv = zzfbVarZzv2;
            }
            zzfbVarZzv.zza(strConcat);
        }
        zzr().zzw().zza("Debug-level message logging enabled");
        if (this.zzaf != this.zzag.get()) {
            zzr().zzf().zza("Not all components initialized", Integer.valueOf(this.zzaf), Integer.valueOf(this.zzag.get()));
        }
        this.zzz = true;
    }

    protected final void zza() {
        zzq().zzd();
        if (zzc().zzc.zza() == 0) {
            zzc().zzc.zza(this.zzp.currentTimeMillis());
        }
        if (Long.valueOf(zzc().zzh.zza()).longValue() == 0) {
            zzr().zzx().zza("Persisting first open", Long.valueOf(this.zza));
            zzc().zzh.zza(this.zza);
        }
        if (this.zzi.zza(zzaq.zzcq)) {
            zzh().zzb.zzb();
        }
        if (!zzag()) {
            if (zzab()) {
                if (!zzi().zzd("android.permission.INTERNET")) {
                    zzr().zzf().zza("App is missing INTERNET permission");
                }
                if (!zzi().zzd("android.permission.ACCESS_NETWORK_STATE")) {
                    zzr().zzf().zza("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!Wrappers.packageManager(this.zzc).isCallerInstantApp() && !this.zzi.zzy()) {
                    if (!zzfv.zza(this.zzc)) {
                        zzr().zzf().zza("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!zzkw.zza(this.zzc, false)) {
                        zzr().zzf().zza("AppMeasurementService not registered/enabled");
                    }
                }
                zzr().zzf().zza("Uploading is not possible. App measurement disabled");
            }
        } else {
            if (!TextUtils.isEmpty(zzy().zzac()) || !TextUtils.isEmpty(zzy().zzad())) {
                zzi();
                if (zzkw.zza(zzy().zzac(), zzc().zzh(), zzy().zzad(), zzc().zzi())) {
                    zzr().zzv().zza("Rechecking which service to use due to a GMP App Id change");
                    zzc().zzk();
                    zzk().zzab();
                    this.zzv.zzah();
                    this.zzv.zzaf();
                    zzc().zzh.zza(this.zza);
                    zzc().zzj.zza(null);
                }
                zzc().zzc(zzy().zzac());
                zzc().zzd(zzy().zzad());
            }
            zzh().zza(zzc().zzj.zza());
            if (zzmv.zzb() && this.zzi.zza(zzaq.zzbu) && !zzi().zzv() && !TextUtils.isEmpty(zzc().zzu.zza())) {
                zzr().zzi().zza("Remote config removed with active feature rollouts");
                zzc().zzu.zza(null);
            }
            if (!TextUtils.isEmpty(zzy().zzac()) || !TextUtils.isEmpty(zzy().zzad())) {
                boolean zZzab = zzab();
                if (!zzc().zzx() && !this.zzi.zzh()) {
                    zzc().zzc(!zZzab);
                }
                if (zZzab) {
                    zzh().zzai();
                }
                zze().zza.zza();
                zzw().zza(new AtomicReference<>());
                if (zzof.zzb() && this.zzi.zza(zzaq.zzcm)) {
                    zzw().zza(zzc().zzx.zza());
                }
            }
        }
        zzc().zzo.zza(this.zzi.zza(zzaq.zzaz));
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzx zzu() {
        return this.zzh;
    }

    public final zzy zzb() {
        return this.zzi;
    }

    public final zzfl zzc() {
        zza((zzgx) this.zzj);
        return this.zzj;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzez zzr() {
        zzb(this.zzk);
        return this.zzk;
    }

    public final zzez zzd() {
        zzez zzezVar = this.zzk;
        if (zzezVar == null || !zzezVar.zzz()) {
            return null;
        }
        return this.zzk;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzfw zzq() {
        zzb(this.zzl);
        return this.zzl;
    }

    public final zzjw zze() {
        zzb(this.zzm);
        return this.zzm;
    }

    public final zzfq zzf() {
        return this.zzy;
    }

    final zzfw zzg() {
        return this.zzl;
    }

    public final zzhh zzh() {
        zzb(this.zzr);
        return this.zzr;
    }

    public final zzkw zzi() {
        zza((zzgx) this.zzn);
        return this.zzn;
    }

    public final zzex zzj() {
        zza((zzgx) this.zzo);
        return this.zzo;
    }

    public final zzev zzk() {
        zzb(this.zzu);
        return this.zzu;
    }

    private final zzie zzai() {
        zzb(this.zzt);
        return this.zzt;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final Context zzn() {
        return this.zzc;
    }

    public final boolean zzl() {
        return TextUtils.isEmpty(this.zzd);
    }

    public final String zzo() {
        return this.zzd;
    }

    public final String zzp() {
        return this.zze;
    }

    public final String zzs() {
        return this.zzf;
    }

    public final boolean zzt() {
        return this.zzg;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final Clock zzm() {
        return this.zzp;
    }

    public final zzin zzv() {
        zzb(this.zzq);
        return this.zzq;
    }

    public final zzis zzw() {
        zzb(this.zzv);
        return this.zzv;
    }

    public final zzai zzx() {
        zzb(this.zzw);
        return this.zzw;
    }

    public final zzes zzy() {
        zzb(this.zzx);
        return this.zzx;
    }

    public final zza zzz() {
        zza zzaVar = this.zzs;
        if (zzaVar != null) {
            return zzaVar;
        }
        throw new IllegalStateException("Component not created");
    }

    public static zzgd zza(Context context, com.google.android.gms.internal.measurement.zzae zzaeVar, Long l) {
        if (zzaeVar != null && (zzaeVar.zze == null || zzaeVar.zzf == null)) {
            zzaeVar = new com.google.android.gms.internal.measurement.zzae(zzaeVar.zza, zzaeVar.zzb, zzaeVar.zzc, zzaeVar.zzd, null, null, zzaeVar.zzg);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzgd.class) {
                if (zzb == null) {
                    zzb = new zzgd(new zzhe(context, zzaeVar, l));
                }
            }
        } else if (zzaeVar != null && zzaeVar.zzg != null && zzaeVar.zzg.containsKey("dataCollectionDefaultEnabled")) {
            zzb.zza(zzaeVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        return zzb;
    }

    private static void zzb(zzgw zzgwVar) {
        if (zzgwVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (zzgwVar.zzz()) {
            return;
        }
        String strValueOf = String.valueOf(zzgwVar.getClass());
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 27).append("Component not initialized: ").append(strValueOf).toString());
    }

    private static void zzb(zzg zzgVar) {
        if (zzgVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (zzgVar.zzv()) {
            return;
        }
        String strValueOf = String.valueOf(zzgVar.getClass());
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 27).append("Component not initialized: ").append(strValueOf).toString());
    }

    private static void zza(zzgx zzgxVar) {
        if (zzgxVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    final void zza(boolean z) {
        this.zzac = Boolean.valueOf(z);
    }

    public final boolean zzaa() {
        return this.zzac != null && this.zzac.booleanValue();
    }

    public final boolean zzab() {
        return zzac() == 0;
    }

    public final int zzac() {
        zzq().zzd();
        if (this.zzi.zzh()) {
            return 1;
        }
        Boolean bool = this.zzae;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        Boolean boolZzv = zzc().zzv();
        if (boolZzv != null) {
            return boolZzv.booleanValue() ? 0 : 3;
        }
        zzy zzyVar = this.zzi;
        zzyVar.zzu();
        Boolean boolZze = zzyVar.zze("firebase_analytics_collection_enabled");
        if (boolZze != null) {
            return boolZze.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.zzad;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        if (GoogleServices.isMeasurementExplicitlyDisabled()) {
            return 6;
        }
        return (!this.zzi.zza(zzaq.zzas) || this.zzac == null || this.zzac.booleanValue()) ? 0 : 7;
    }

    final void zzae() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    final void zza(zzgw zzgwVar) {
        this.zzaf++;
    }

    final void zza(zzg zzgVar) {
        this.zzaf++;
    }

    final void zzaf() {
        this.zzag.incrementAndGet();
    }

    protected final boolean zzag() {
        if (!this.zzz) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        zzq().zzd();
        Boolean bool = this.zzaa;
        if (bool == null || this.zzab == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.zzp.elapsedRealtime() - this.zzab) > 1000)) {
            this.zzab = this.zzp.elapsedRealtime();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(zzi().zzd("android.permission.INTERNET") && zzi().zzd("android.permission.ACCESS_NETWORK_STATE") && (Wrappers.packageManager(this.zzc).isCallerInstantApp() || this.zzi.zzy() || (zzfv.zza(this.zzc) && zzkw.zza(this.zzc, false))));
            this.zzaa = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!zzi().zza(zzy().zzac(), zzy().zzad(), zzy().zzae()) && TextUtils.isEmpty(zzy().zzad())) {
                    z = false;
                }
                this.zzaa = Boolean.valueOf(z);
            }
        }
        return this.zzaa.booleanValue();
    }

    public final void zzah() {
        zzq().zzd();
        zzb(zzai());
        String strZzab = zzy().zzab();
        Pair<String, Boolean> pairZza = zzc().zza(strZzab);
        if (!this.zzi.zzi().booleanValue() || ((Boolean) pairZza.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairZza.first)) {
            zzr().zzw().zza("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        if (!zzai().zzg()) {
            zzr().zzi().zza("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        URL urlZza = zzi().zza(zzy().zzt().zzf(), strZzab, (String) pairZza.first, zzc().zzt.zza() - 1);
        zzie zzieVarZzai = zzai();
        zzih zzihVar = new zzih(this) { // from class: com.google.android.gms.measurement.internal.zzgc
            private final zzgd zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.measurement.internal.zzih
            public final void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
                this.zza.zza(str, i, th, bArr, map);
            }
        };
        zzieVarZzai.zzd();
        zzieVarZzai.zzaa();
        Preconditions.checkNotNull(urlZza);
        Preconditions.checkNotNull(zzihVar);
        zzieVarZzai.zzq().zzb(new zzig(zzieVarZzai, strZzab, urlZza, null, null, zzihVar));
    }

    final /* synthetic */ void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if ((i != 200 && i != 204 && i != 304) || th != null) {
            zzr().zzi().zza("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
            return;
        }
        zzc().zzs.zza(true);
        if (bArr.length == 0) {
            zzr().zzw().zza("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            String strOptString2 = jSONObject.optString("gclid", "");
            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(strOptString)) {
                zzr().zzw().zza("Deferred Deep Link is empty.");
                return;
            }
            zzkw zzkwVarZzi = zzi();
            zzkwVarZzi.zzb();
            if (TextUtils.isEmpty(strOptString) || (listQueryIntentActivities = zzkwVarZzi.zzn().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) == null || listQueryIntentActivities.isEmpty()) {
                zzr().zzi().zza("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gclid", strOptString2);
            bundle.putString("_cis", "ddp");
            this.zzr.zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmp", bundle);
            zzkw zzkwVarZzi2 = zzi();
            if (TextUtils.isEmpty(strOptString) || !zzkwVarZzi2.zza(strOptString, dOptDouble)) {
                return;
            }
            zzkwVarZzi2.zzn().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
        } catch (JSONException e) {
            zzr().zzf().zza("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }
}
