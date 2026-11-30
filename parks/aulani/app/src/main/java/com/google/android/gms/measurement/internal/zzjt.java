package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjx;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzjt<T extends Context & zzjx> {
    private final T zza;

    public zzjt(T t) {
        Preconditions.checkNotNull(t);
        this.zza = t;
    }

    public final void zza() {
        zzgd zzgdVarZza = zzgd.zza(this.zza, null, null);
        zzez zzezVarZzr = zzgdVarZza.zzr();
        zzgdVarZza.zzu();
        zzezVarZzr.zzx().zza("Local AppMeasurementService is starting up");
    }

    public final void zzb() {
        zzgd zzgdVarZza = zzgd.zza(this.zza, null, null);
        zzez zzezVarZzr = zzgdVarZza.zzr();
        zzgdVarZza.zzu();
        zzezVarZzr.zzx().zza("Local AppMeasurementService is shutting down");
    }

    public final int zza(final Intent intent, int i, final int i2) {
        zzgd zzgdVarZza = zzgd.zza(this.zza, null, null);
        final zzez zzezVarZzr = zzgdVarZza.zzr();
        if (intent == null) {
            zzezVarZzr.zzi().zza("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzgdVarZza.zzu();
        zzezVarZzr.zzx().zza("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zza(new Runnable(this, i2, zzezVarZzr, intent) { // from class: com.google.android.gms.measurement.internal.zzjs
                private final zzjt zza;
                private final int zzb;
                private final zzez zzc;
                private final Intent zzd;

                {
                    this.zza = this;
                    this.zzb = i2;
                    this.zzc = zzezVarZzr;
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
        zzkk zzkkVarZza = zzkk.zza(this.zza);
        zzkkVarZza.zzq().zza(new zzju(this, zzkkVarZza, runnable));
    }

    public final IBinder zza(Intent intent) {
        if (intent == null) {
            zzc().zzf().zza("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzge(zzkk.zza(this.zza));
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

    public final boolean zza(final JobParameters jobParameters) {
        zzgd zzgdVarZza = zzgd.zza(this.zza, null, null);
        final zzez zzezVarZzr = zzgdVarZza.zzr();
        String string = jobParameters.getExtras().getString(AnalyticsConstants.ACTION);
        zzgdVarZza.zzu();
        zzezVarZzr.zzx().zza("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        zza(new Runnable(this, zzezVarZzr, jobParameters) { // from class: com.google.android.gms.measurement.internal.zzjv
            private final zzjt zza;
            private final zzez zzb;
            private final JobParameters zzc;

            {
                this.zza = this;
                this.zzb = zzezVarZzr;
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

    private final zzez zzc() {
        return zzgd.zza(this.zza, null, null).zzr();
    }

    final /* synthetic */ void zza(zzez zzezVar, JobParameters jobParameters) {
        zzezVar.zzx().zza("AppMeasurementJobService processed last upload request.");
        this.zza.zza(jobParameters, false);
    }

    final /* synthetic */ void zza(int i, zzez zzezVar, Intent intent) {
        if (this.zza.zza(i)) {
            zzezVar.zzx().zza("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            zzc().zzx().zza("Completed wakeful intent.");
            this.zza.zza(intent);
        }
    }
}
