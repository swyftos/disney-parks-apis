package com.google.android.recaptcha.internal;

import java.util.TimerTask;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzgu extends TimerTask {
    final /* synthetic */ zzgz zza;

    public zzgu(zzgz zzgzVar) {
        this.zza = zzgzVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            int i = zzby.zza;
            i.d(((zzcr) LazyKt.lazy(zzgw.zza).getValue()).zza(), (CoroutineContext) null, (r0) null, new zzgv(this.zza, null), 3, (Object) null);
        } catch (Exception unused) {
        }
    }
}
