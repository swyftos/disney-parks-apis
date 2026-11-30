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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzdz {

    @Nullable
    private static zzeh zza;

    @NotNull
    public static final zzeh zza(@NotNull Application application) {
        zzeh zzehVar = zza;
        if (zzehVar == null) {
            zzehVar = new zzeh(application);
        }
        if (zza == null) {
            zza = zzehVar;
        }
        return zzehVar;
    }

    @Nullable
    public static final Object zzb(@NotNull Application application, @NotNull String str, long j, @NotNull Continuation continuation) throws k3, RecaptchaException, ApiException {
        return zzeh.zzd(zza(application), str, j, null, null, continuation, 12, null);
    }

    @NotNull
    public static final Task zzc(@NotNull Application application, @NotNull String str, long j) throws k3, RecaptchaException, ApiException {
        return zzbv.zza(i.b(zza(application).zza().zza(), (CoroutineContext) null, (r0) null, new zzdx(application, str, j, null), 3, (Object) null));
    }

    @Nullable
    public static final Object zzd(@NotNull Application application, @NotNull String str, @NotNull Continuation continuation) throws RecaptchaException, ApiException {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, continuation, 2, null);
    }

    @NotNull
    public static final Task zze(@NotNull Application application, @NotNull String str) throws RecaptchaException, ApiException {
        return zzbv.zza(i.b(zza(application).zza().zza(), (CoroutineContext) null, (r0) null, new zzdy(application, str, null), 3, (Object) null));
    }
}
