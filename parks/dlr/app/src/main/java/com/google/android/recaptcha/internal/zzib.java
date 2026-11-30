package com.google.android.recaptcha.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzib {

    @NotNull
    private final Lazy zza;

    @NotNull
    private final Lazy zzb;

    public zzib() {
        int i = zzby.zza;
        this.zza = LazyKt.lazy(zzhz.zza);
        this.zzb = LazyKt.lazy(zzia.zza);
    }

    public static final /* synthetic */ zzbt zza(zzib zzibVar) {
        return (zzbt) zzibVar.zza.getValue();
    }

    public static final /* synthetic */ zzhn zzb(zzib zzibVar) {
        return (zzhn) zzibVar.zzb.getValue();
    }

    @Nullable
    public final Object zzc(@NotNull zzxn zzxnVar, @NotNull Continuation continuation) throws zzcg {
        return new zzhg(new zzhv(this, zzxnVar, null));
    }
}
