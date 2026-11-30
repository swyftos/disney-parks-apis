package com.google.firebase.analytics;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
final class zza implements Callable<String> {
    private final /* synthetic */ FirebaseAnalytics zza;

    zza(FirebaseAnalytics firebaseAnalytics) {
        this.zza = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        String strZzb = this.zza.zzb();
        if (strZzb != null) {
            return strZzb;
        }
        String strZzh = this.zza.zzb.zzh();
        if (strZzh == null) {
            throw new TimeoutException();
        }
        this.zza.zza(strZzh);
        return strZzh;
    }
}
