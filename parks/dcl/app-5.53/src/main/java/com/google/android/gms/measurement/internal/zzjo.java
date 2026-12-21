package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjs;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzjo<T extends Context & zzjs> {
    private final T zza;

    public zzjo(T t) {
        Preconditions.checkNotNull(t);
        this.zza = t;
    }

    public final void zza() {
        zzfy zzfyVarZza = zzfy.zza(this.zza, null, null);
        zzeu zzeuVarZzr = zzfyVarZza.zzr();
        zzfyVarZza.zzu();
        zzeuVarZzr.zzx().zza("Local AppMeasurementService is starting up");
    }

    public final void zzb() {
        zzfy zzfyVarZza = zzfy.zza(this.zza, null, null);
        zzeu zzeuVarZzr = zzfyVarZza.zzr();
        zzfyVarZza.zzu();
        zzeuVarZzr.zzx().zza("Local AppMeasurementService is shutting down");
    }

    public final int zza(final Intent intent, int i, final int i2) {
        zzfy zzfyVarZza = zzfy.zza(this.zza, null, null);
        final zzeu zzeuVarZzr = zzfyVarZza.zzr();
        if (intent == null) {
            zzeuVarZzr.zzi().zza("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzfyVarZza.zzu();
        zzeuVarZzr.zzx().zza("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zza(new Runnable(this, i2, zzeuVarZzr, intent) { // from class: com.google.android.gms.measurement.internal.zzjr
                private final zzjo zza;
                private final int zzb;
                private final zzeu zzc;
                private final Intent zzd;

                {
                    this.zza = this;
                    this.zzb = i2;
                    this.zzc = zzeuVarZzr;
                    this.zzd = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(this.zzb, this.zzc, this.zzd);
                }
            });
        }
        return 2;
    }

    private final void zza(Runnable runnable) {
        zzkj zzkjVarZza = zzkj.zza(this.zza);
        zzkjVarZza.zzq().zza(new zzjt(this, zzkjVarZza, runnable));
    }

    public final IBinder zza(Intent intent) {
        if (intent == null) {
            zzc().zzf().zza("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzgd(zzkj.zza(this.zza));
        }
        zzc().zzi().zza("onBind received unknown action", action);
        return null;
    }

    public final boolean zzb(Intent intent) {
        if (intent == null) {
            zzc().zzf().zza("onUnbind called with null intent");
            return true;
        }
        zzc().zzx().zza("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    @TargetApi(24)
    public final boolean zza(final JobParameters jobParameters) {
        zzfy zzfyVarZza = zzfy.zza(this.zza, null, null);
        final zzeu zzeuVarZzr = zzfyVarZza.zzr();
        String string = jobParameters.getExtras().getString(OnBoardMetricsAnalyticsConstants.ACTION);
        zzfyVarZza.zzu();
        zzeuVarZzr.zzx().zza("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        zza(new Runnable(this, zzeuVarZzr, jobParameters) { // from class: com.google.android.gms.measurement.internal.zzjq
            private final zzjo zza;
            private final zzeu zzb;
            private final JobParameters zzc;

            {
                this.zza = this;
                this.zzb = zzeuVarZzr;
                this.zzc = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(this.zzb, this.zzc);
            }
        });
        return true;
    }

    public final void zzc(Intent intent) {
        if (intent == null) {
            zzc().zzf().zza("onRebind called with null intent");
        } else {
            zzc().zzx().zza("onRebind called. action", intent.getAction());
        }
    }

    private final zzeu zzc() {
        return zzfy.zza(this.zza, null, null).zzr();
    }

    final /* synthetic */ void zza(zzeu zzeuVar, JobParameters jobParameters) {
        zzeuVar.zzx().zza("AppMeasurementJobService processed last upload request.");
        this.zza.zza(jobParameters, false);
    }

    final /* synthetic */ void zza(int i, zzeu zzeuVar, Intent intent) {
        if (this.zza.zza(i)) {
            zzeuVar.zzx().zza("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            zzc().zzx().zza("Completed wakeful intent.");
            this.zza.zza(intent);
        }
    }
}
