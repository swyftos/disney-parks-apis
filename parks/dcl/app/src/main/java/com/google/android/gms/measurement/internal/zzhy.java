package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
@TargetApi(14)
final class zzhy implements Application.ActivityLifecycleCallbacks {
    private final /* synthetic */ zzhc zza;

    private zzhy(zzhc zzhcVar) {
        this.zza = zzhcVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        zzhy zzhyVar;
        String str;
        try {
            this.zza.zzr().zzx().zza("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent == null) {
                this.zza.zzi().zza(activity, bundle);
                return;
            }
            Uri data = intent.getData();
            if (data == null || !data.isHierarchical()) {
                this.zza.zzi().zza(activity, bundle);
                return;
            }
            this.zza.zzp();
            if (zzkr.zza(intent)) {
                str = "gs";
            } else {
                str = PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE;
            }
            String str2 = str;
            String queryParameter = data.getQueryParameter("referrer");
            zzhyVar = this;
            try {
                try {
                    this.zza.zzq().zza(new zzib(zzhyVar, bundle == null, data, str2, queryParameter));
                    zzhyVar.zza.zzi().zza(activity, bundle);
                    return;
                } catch (Exception e) {
                    e = e;
                    zzhyVar.zza.zzr().zzf().zza("Throwable caught in onActivityCreated", e);
                    zzhyVar.zza.zzi().zza(activity, bundle);
                }
            } catch (Throwable th) {
                th = th;
                zzhyVar.zza.zzi().zza(activity, bundle);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            zzhyVar = this;
        } catch (Throwable th2) {
            th = th2;
            zzhyVar = this;
            zzhyVar.zza.zzi().zza(activity, bundle);
            throw th;
        }
        zzhyVar.zza.zzr().zzf().zza("Throwable caught in onActivityCreated", e);
        zzhyVar.zza.zzi().zza(activity, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(boolean z, Uri uri, String str, String str2) {
        Bundle bundleZza;
        Bundle bundleZza2;
        this.zza.zzd();
        try {
            if (this.zza.zzt().zza(zzaq.zzbh) || this.zza.zzt().zza(zzaq.zzbj) || this.zza.zzt().zza(zzaq.zzbi)) {
                zzkr zzkrVarZzp = this.zza.zzp();
                if (!TextUtils.isEmpty(str2)) {
                    if (!str2.contains("gclid") && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium")) {
                        zzkrVarZzp.zzr().zzw().zza("Activity created with data 'referrer' without required params");
                    } else {
                        bundleZza = zzkrVarZzp.zza(Uri.parse(str2.length() != 0 ? "https://google.com/search?".concat(str2) : new String("https://google.com/search?")));
                        if (bundleZza != null) {
                            bundleZza.putString("_cis", "referrer");
                        }
                    }
                }
                bundleZza = null;
            } else {
                bundleZza = null;
            }
            if (z) {
                bundleZza2 = this.zza.zzp().zza(uri);
                if (bundleZza2 != null) {
                    bundleZza2.putString("_cis", "intent");
                    if (this.zza.zzt().zza(zzaq.zzbh) && !bundleZza2.containsKey("gclid") && bundleZza != null && bundleZza.containsKey("gclid")) {
                        bundleZza2.putString("_cer", String.format("gclid=%s", bundleZza.getString("gclid")));
                    }
                    this.zza.zza(str, "_cmp", bundleZza2);
                    if (this.zza.zzt().zza(zzaq.zzcq)) {
                        this.zza.zzb.zza(str, bundleZza2);
                    }
                }
            } else {
                bundleZza2 = null;
            }
            if (this.zza.zzt().zza(zzaq.zzbj) && !this.zza.zzt().zza(zzaq.zzbi) && bundleZza != null && bundleZza.containsKey("gclid") && (bundleZza2 == null || !bundleZza2.containsKey("gclid"))) {
                this.zza.zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_lgclid", (Object) bundleZza.getString("gclid"), true);
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.zza.zzr().zzw().zza("Activity created with referrer", str2);
            if (this.zza.zzt().zza(zzaq.zzbi)) {
                if (bundleZza != null) {
                    this.zza.zza(str, "_cmp", bundleZza);
                    if (this.zza.zzt().zza(zzaq.zzcq)) {
                        this.zza.zzb.zza(str, bundleZza);
                    }
                } else {
                    this.zza.zzr().zzw().zza("Referrer does not contain valid parameters", str2);
                }
                this.zza.zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_ldl", (Object) null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                this.zza.zzr().zzw().zza("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                this.zza.zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_ldl", (Object) str2, true);
            }
        } catch (Exception e) {
            this.zza.zzr().zzf().zza("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.zza.zzi().zzc(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.zza.zzi().zzb(activity);
        zzjv zzjvVarZzk = this.zza.zzk();
        zzjvVarZzk.zzq().zza(new zzjx(zzjvVarZzk, zzjvVarZzk.zzm().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zzjv zzjvVarZzk = this.zza.zzk();
        zzjvVarZzk.zzq().zza(new zzju(zzjvVarZzk, zzjvVarZzk.zzm().elapsedRealtime()));
        this.zza.zzi().zza(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.zza.zzi().zzb(activity, bundle);
    }

    /* synthetic */ zzhy(zzhc zzhcVar, zzhh zzhhVar) {
        this(zzhcVar);
    }
}
