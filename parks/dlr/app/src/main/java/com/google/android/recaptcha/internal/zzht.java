package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzht {

    @NotNull
    private final Lazy zza;

    @NotNull
    private final Lazy zzb;

    public zzht() {
        int i = zzby.zza;
        this.zza = LazyKt.lazy(zzhr.zza);
        this.zzb = LazyKt.lazy(zzhs.zza);
    }

    public static final /* synthetic */ zzhn zza(zzht zzhtVar) {
        return (zzhn) zzhtVar.zzb.getValue();
    }

    public static final /* synthetic */ zzig zzb(zzht zzhtVar) {
        return (zzig) zzhtVar.zza.getValue();
    }

    @Nullable
    public final Object zzc(@NotNull String str, @NotNull zzzd zzzdVar, @NotNull Continuation continuation) throws RecaptchaException {
        return q0.g(new zzhq(this, str, zzzdVar, null), continuation);
    }
}
