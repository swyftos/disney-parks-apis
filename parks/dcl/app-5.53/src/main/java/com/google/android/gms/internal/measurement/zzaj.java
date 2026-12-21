package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzaj extends zzag.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ Context zze;
    private final /* synthetic */ Bundle zzf;
    private final /* synthetic */ zzag zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaj(zzag zzagVar, String str, String str2, Context context, Bundle bundle) {
        super(zzagVar);
        this.zzg = zzagVar;
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    public final void zza() {
        String str;
        String str2;
        String str3;
        boolean z;
        int iMax;
        try {
            this.zzg.zzf = new ArrayList();
            zzag zzagVar = this.zzg;
            if (zzag.zzc(this.zzc, this.zzd)) {
                str3 = this.zzd;
                str2 = this.zzc;
                str = this.zzg.zzc;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            zzag.zzh(this.zze);
            boolean z2 = zzag.zzh.booleanValue() || str2 != null;
            zzag zzagVar2 = this.zzg;
            zzagVar2.zzm = zzagVar2.zza(this.zze, z2);
            if (this.zzg.zzm == null) {
                LogInstrumentation.w(this.zzg.zzc, "Failed to connect to measurement client.");
                return;
            }
            int iZzg = zzag.zzg(this.zze);
            int iZzf = zzag.zzf(this.zze);
            if (z2) {
                iMax = Math.max(iZzg, iZzf);
                z = iZzf < iZzg;
            } else {
                if (iZzg > 0) {
                    iZzf = iZzg;
                }
                z = iZzg > 0;
                iMax = iZzf;
            }
            this.zzg.zzm.initialize(ObjectWrapper.wrap(this.zze), new zzae(29000L, iMax, z, str, str2, str3, this.zzf), this.zza);
        } catch (Exception e) {
            this.zzg.zza(e, true, false);
        }
    }
}
