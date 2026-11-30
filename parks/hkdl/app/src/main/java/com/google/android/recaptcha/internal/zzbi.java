package com.google.android.recaptcha.internal;

import java.util.TimerTask;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzbi extends TimerTask {
    final /* synthetic */ zzbo zza;
    final /* synthetic */ zzhk zzb;

    public zzbi(zzbo zzboVar, zzhk zzhkVar) {
        this.zza = zzboVar;
        this.zzb = zzhkVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzbo zzboVar = this.zza;
        i.d(zzbo.zzb(zzboVar).zzc(), (CoroutineContext) null, (r0) null, new zzbh(zzboVar, this.zzb, null), 3, (Object) null);
    }
}
