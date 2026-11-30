package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzid implements Application.ActivityLifecycleCallbacks {
    private final /* synthetic */ zzhh zza;

    private zzid(zzhh zzhhVar) {
        this.zza = zzhhVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        zzid zzidVar;
        String str;
        try {
            try {
                this.zza.zzr().zzx().zza("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    this.zza.zzi().zza(activity, bundle);
                    return;
                }
                Uri data = intent.getData();
                if (data != null && data.isHierarchical()) {
                    this.zza.zzp();
                    if (zzkw.zza(intent)) {
                        str = "gs";
                    } else {
                        str = TtmlNode.TEXT_EMPHASIS_AUTO;
                    }
                    String str2 = str;
                    String queryParameter = data.getQueryParameter("referrer");
                    zzidVar = this;
                    try {
                        this.zza.zzq().zza(new zzic(zzidVar, bundle == null, data, str2, queryParameter));
                        zzidVar.zza.zzi().zza(activity, bundle);
                        return;
                    } catch (Exception e) {
                        e = e;
                    }
                }
                this.zza.zzi().zza(activity, bundle);
                return;
            } catch (Throwable th) {
                th = th;
                this.zza.zzi().zza(activity, bundle);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            zzidVar = this;
        } catch (Throwable th2) {
            th = th2;
            this.zza.zzi().zza(activity, bundle);
            throw th;
        }
        zzidVar.zza.zzr().zzf().zza("Throwable caught in onActivityCreated", e);
        zzidVar.zza.zzi().zza(activity, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(boolean z, Uri uri, String str, String str2) {
        Bundle bundleZza;
        Bundle bundleZza2;
        this.zza.zzd();
        try {
            if (this.zza.zzt().zza(zzaq.zzbh) || this.zza.zzt().zza(zzaq.zzbj) || this.zza.zzt().zza(zzaq.zzbi)) {
                zzkw zzkwVarZzp = this.zza.zzp();
                if (!TextUtils.isEmpty(str2)) {
                    if (!str2.contains("gclid") && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium")) {
                        zzkwVarZzp.zzr().zzw().zza("Activity created with data 'referrer' without required params");
                    } else {
                        String strValueOf = String.valueOf(str2);
                        bundleZza = zzkwVarZzp.zza(Uri.parse(strValueOf.length() != 0 ? "https://google.com/search?".concat(strValueOf) : new String("https://google.com/search?")));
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
                this.zza.zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_lgclid", (Object) bundleZza.getString("gclid"), true);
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
                this.zza.zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", (Object) null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                this.zza.zzr().zzw().zza("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                this.zza.zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", (Object) str2, true);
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
        zzjw zzjwVarZzk = this.zza.zzk();
        zzjwVarZzk.zzq().zza(new zzjy(zzjwVarZzk, zzjwVarZzk.zzm().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zzjw zzjwVarZzk = this.zza.zzk();
        zzjwVarZzk.zzq().zza(new zzjz(zzjwVarZzk, zzjwVarZzk.zzm().elapsedRealtime()));
        this.zza.zzi().zza(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.zza.zzi().zzb(activity, bundle);
    }

    /* synthetic */ zzid(zzhh zzhhVar, zzhi zzhiVar) {
        this(zzhhVar);
    }
}
