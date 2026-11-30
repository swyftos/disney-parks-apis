package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.maps.internal.zzcc;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public final class MapsApiSettings {
    public static final /* synthetic */ int zza = 0;
    private static final String zzb = "MapsApiSettings";

    private MapsApiSettings() {
    }

    public static void addInternalUsageAttributionId(Context context, String str) {
        try {
            zzcc.zzb(new zzaj(context, str));
        } catch (RemoteException e) {
            LogInstrumentation.e(zzb, "Failed to add internal usage attribution id.", e);
        }
    }
}
