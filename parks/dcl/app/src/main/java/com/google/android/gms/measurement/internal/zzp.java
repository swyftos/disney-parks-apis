package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzp {
    private final zzfy zza;

    public zzp(zzfy zzfyVar) {
        this.zza = zzfyVar;
    }

    final void zza() {
        this.zza.zzq().zzd();
        if (zzd()) {
            if (zzc()) {
                this.zza.zzc().zzv.zza(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.zza.zzh().zza(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_cmpx", bundle);
            } else {
                String strZza = this.zza.zzc().zzv.zza();
                if (TextUtils.isEmpty(strZza)) {
                    this.zza.zzr().zzg().zza("Cache still valid but referrer not found");
                } else {
                    long jZza = ((this.zza.zzc().zzw.zza() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strZza);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jZza);
                    this.zza.zzh().zza((String) pair.first, "_cmp", (Bundle) pair.second);
                }
                this.zza.zzc().zzv.zza(null);
            }
            this.zza.zzc().zzw.zza(0L);
        }
    }

    final void zza(String str, Bundle bundle) {
        String string;
        this.zza.zzq().zzd();
        if (this.zza.zzab()) {
            return;
        }
        if (bundle == null || bundle.isEmpty()) {
            string = null;
        } else {
            if (str == null || str.isEmpty()) {
                str = PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE;
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.zza.zzc().zzv.zza(string);
        this.zza.zzc().zzw.zza(this.zza.zzm().currentTimeMillis());
    }

    final void zzb() {
        if (zzd() && zzc()) {
            this.zza.zzc().zzv.zza(null);
        }
    }

    private final boolean zzc() {
        return zzd() && this.zza.zzm().currentTimeMillis() - this.zza.zzc().zzw.zza() > this.zza.zzb().zza((String) null, zzaq.zzcr);
    }

    private final boolean zzd() {
        return this.zza.zzc().zzw.zza() > 0;
    }
}
