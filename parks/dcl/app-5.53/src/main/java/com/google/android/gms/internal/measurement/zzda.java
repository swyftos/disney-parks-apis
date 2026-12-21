package com.google.android.gms.internal.measurement;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzda extends zzcv<Boolean> {
    zzda(zzdb zzdbVar, String str, Boolean bool, boolean z) {
        super(zzdbVar, str, bool, z, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcv
    final /* synthetic */ Boolean zza(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzcg.zzb.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (zzcg.zzc.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String strZzb = super.zzb();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 28 + strValueOf.length());
        sb.append("Invalid boolean value for ");
        sb.append(strZzb);
        sb.append(": ");
        sb.append(strValueOf);
        LogInstrumentation.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
