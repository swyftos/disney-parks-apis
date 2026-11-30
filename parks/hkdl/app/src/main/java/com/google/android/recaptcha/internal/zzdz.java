package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.i;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzdz {
    private static zzeh zza;

    public static final zzeh zza(Application application) {
        zzeh zzehVar = zza;
        if (zzehVar == null) {
            zzehVar = new zzeh(application);
        }
        if (zza == null) {
            zza = zzehVar;
        }
        return zzehVar;
    }

    public static final Object zzb(Application application, String str, long j, Continuation continuation) throws k3, RecaptchaException, ApiException {
        return zzeh.zzd(zza(application), str, j, null, null, continuation, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) throws k3, RecaptchaException, ApiException {
        return zzbv.zza(i.b(zza(application).zza().zza(), (CoroutineContext) null, (r0) null, new zzdx(application, str, j, null), 3, (Object) null));
    }

    public static final Object zzd(Application application, String str, Continuation continuation) throws RecaptchaException, ApiException {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, continuation, 2, null);
    }

    public static final Task zze(Application application, String str) throws RecaptchaException, ApiException {
        return zzbv.zza(i.b(zza(application).zza().zza(), (CoroutineContext) null, (r0) null, new zzdy(application, str, null), 3, (Object) null));
    }
}
