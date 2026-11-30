package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzge implements zzdw {

    @NotNull
    private final zzfp zza;

    @NotNull
    private zzdv zzb = zzdv.zza;
    private zzxn zzc;

    public zzge(@NotNull zzfp zzfpVar) {
        this.zza = zzfpVar;
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    @Nullable
    public final Object zza(@NotNull String str, @NotNull RecaptchaAction recaptchaAction, long j, @NotNull Continuation continuation) {
        return new zzhg(new zzgc(this, j, str, recaptchaAction, null));
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    @Nullable
    public final Object zzb(long j, @NotNull Continuation continuation) {
        return new zzhg(new zzgd(this, j, null));
    }
}
