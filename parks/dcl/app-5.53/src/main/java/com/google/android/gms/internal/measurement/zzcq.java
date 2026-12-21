package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import androidx.core.content.PermissionChecker;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzcq implements zzcl {
    private static zzcq zza;
    private final Context zzb;
    private final ContentObserver zzc;

    static zzcq zza(Context context) {
        zzcq zzcqVar;
        synchronized (zzcq.class) {
            try {
                if (zza == null) {
                    zza = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzcq(context) : new zzcq();
                }
                zzcqVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzcqVar;
    }

    private zzcq(Context context) {
        this.zzb = context;
        zzcs zzcsVar = new zzcs(this, null);
        this.zzc = zzcsVar;
        context.getContentResolver().registerContentObserver(zzcg.zza, true, zzcsVar);
    }

    private zzcq() {
        this.zzb = null;
        this.zzc = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzcl
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final String zza(final String str) {
        if (this.zzb == null) {
            return null;
        }
        try {
            return (String) zzco.zza(new zzcn(this, str) { // from class: com.google.android.gms.internal.measurement.zzcp
                private final zzcq zza;
                private final String zzb;

                {
                    this.zza = this;
                    this.zzb = str;
                }

                @Override // com.google.android.gms.internal.measurement.zzcn
                public final Object zza() {
                    return this.zza.zzb(this.zzb);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String strValueOf = String.valueOf(str);
            LogInstrumentation.e("GservicesLoader", strValueOf.length() != 0 ? "Unable to read GServices for: ".concat(strValueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    static synchronized void zza() {
        Context context;
        try {
            zzcq zzcqVar = zza;
            if (zzcqVar != null && (context = zzcqVar.zzb) != null && zzcqVar.zzc != null) {
                context.getContentResolver().unregisterContentObserver(zza.zzc);
            }
            zza = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ String zzb(String str) {
        return zzcg.zza(this.zzb.getContentResolver(), str, (String) null);
    }
}
