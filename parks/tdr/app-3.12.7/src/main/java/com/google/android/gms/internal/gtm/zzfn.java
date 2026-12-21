package com.google.android.gms.internal.gtm;

import V4.a;
import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.gtm.zzfm;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzfn<T extends Context & zzfm> {
    private static Boolean zza;
    private final Handler zzb;
    private final T zzc;

    public zzfn(T t10) {
        C2608m.l(t10);
        this.zzc = t10;
        this.zzb = new zzga();
    }

    public static boolean zzh(Context context) {
        C2608m.l(context);
        Boolean bool = zza;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = false;
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"), 0);
            if (serviceInfo != null && serviceInfo.enabled) {
                z10 = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        zza = Boolean.valueOf(z10);
        return z10;
    }

    public final int zza(Intent intent, int i10, final int i11) {
        try {
            synchronized (zzfi.zza) {
                try {
                    a aVar = zzfi.zzb;
                    if (aVar != null && aVar.b()) {
                        aVar.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (SecurityException unused) {
        }
        zzbv zzbvVarZzg = zzbv.zzg(this.zzc);
        final zzfb zzfbVarZzm = zzbvVarZzg.zzm();
        if (intent == null) {
            zzfbVarZzm.zzR("AnalyticsService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzbvVarZzg.zzj();
        zzfbVarZzm.zzQ("Local AnalyticsService called. startId, action", Integer.valueOf(i11), action);
        if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(action)) {
            zzg(new Runnable() { // from class: com.google.android.gms.internal.gtm.zzfj
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc(i11, zzfbVarZzm);
                }
            });
        }
        return 2;
    }

    public final /* synthetic */ void zzc(int i10, zzfb zzfbVar) {
        if (this.zzc.callServiceStopSelfResult(i10)) {
            zzfbVar.zzO("Local AnalyticsService processed last dispatch request");
        }
    }

    public final /* synthetic */ void zzd(zzfb zzfbVar, JobParameters jobParameters) {
        zzfbVar.zzO("AnalyticsJobService processed last dispatch request");
        this.zzc.zza(jobParameters, false);
    }

    public final void zze() {
        zzbv zzbvVarZzg = zzbv.zzg(this.zzc);
        zzfb zzfbVarZzm = zzbvVarZzg.zzm();
        zzbvVarZzg.zzj();
        zzfbVarZzm.zzO("Local AnalyticsService is starting up");
    }

    public final void zzf() {
        zzbv zzbvVarZzg = zzbv.zzg(this.zzc);
        zzfb zzfbVarZzm = zzbvVarZzg.zzm();
        zzbvVarZzg.zzj();
        zzfbVarZzm.zzO("Local AnalyticsService is shutting down");
    }

    public final void zzg(Runnable runnable) {
        zzbv.zzg(this.zzc).zzf().zze(new zzfl(this, runnable));
    }

    @TargetApi(24)
    public final boolean zzi(final JobParameters jobParameters) {
        zzbv zzbvVarZzg = zzbv.zzg(this.zzc);
        final zzfb zzfbVarZzm = zzbvVarZzg.zzm();
        String string = jobParameters.getExtras().getString("action");
        zzbvVarZzg.zzj();
        zzfbVarZzm.zzP("Local AnalyticsJobService called. action", string);
        if (!"com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(string)) {
            return true;
        }
        zzg(new Runnable() { // from class: com.google.android.gms.internal.gtm.zzfk
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd(zzfbVarZzm, jobParameters);
            }
        });
        return true;
    }
}
