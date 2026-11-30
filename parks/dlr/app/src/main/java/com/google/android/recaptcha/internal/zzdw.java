package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface zzdw {
    @Nullable
    Object zza(@NotNull String str, @NotNull RecaptchaAction recaptchaAction, long j, @NotNull Continuation continuation) throws zzcg;

    @Nullable
    Object zzb(long j, @NotNull Continuation continuation) throws zzcg;
}
