package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class zzg {
    private boolean zza;

    @Nullable
    protected abstract Object zza(@NotNull String str, @NotNull Continuation continuation);

    @Nullable
    protected abstract Object zzb(@NotNull String str, @NotNull Continuation continuation) throws zzcg;

    @Nullable
    protected Object zzc(@NotNull zzcg zzcgVar, @NotNull Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Nullable
    protected abstract Object zzd(@NotNull zzxn zzxnVar, @NotNull Continuation continuation) throws zzcg;

    @Nullable
    protected Object zze(@NotNull String str, long j, @NotNull Exception exc, @NotNull Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Nullable
    protected Object zzf(@NotNull Exception exc, @NotNull Continuation continuation) {
        return zzh.zza(exc, new zzcg(zzce.zzb, zzcd.zzap, exc.getMessage(), null, 8, null));
    }

    protected void zzh(@NotNull zzyg zzygVar) {
    }

    public final boolean zzi() {
        return this.zza;
    }

    @NotNull
    protected abstract int zzj();

    @NotNull
    protected abstract int zzk();
}
