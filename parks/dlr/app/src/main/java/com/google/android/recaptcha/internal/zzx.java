package com.google.android.recaptcha.internal;

import android.content.ContentResolver;
import android.os.Build;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzx implements zzar {

    @NotNull
    private final Lazy zza;

    public zzx() {
        int i = zzby.zza;
        this.zza = LazyKt.lazy(zzw.zza);
    }

    public static final /* synthetic */ ContentResolver zzb(zzx zzxVar) {
        return (ContentResolver) zzxVar.zza.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final int zza() {
        return 17;
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzc(String str, Continuation continuation) {
        return zzam.zza(this, str, continuation);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzd(zzxp zzxpVar, Continuation continuation) {
        return zzhj.zzd(36, zza(), new zzap(this, zzxpVar, null), continuation);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    @Nullable
    public final Object zze(@NotNull String str, @NotNull Continuation continuation) {
        return new zzhg(new zzv(this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzf(zzxp zzxpVar, Continuation continuation) {
        return zzam.zzc(this, zzxpVar, continuation);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    @Nullable
    public final Object zzg(@NotNull Exception exc, @NotNull Continuation continuation) {
        int i = Build.VERSION.SDK_INT;
        zzys zzysVarZzf = zzyt.zzf();
        zzysVarZzf.zzr(16);
        zzysVarZzf.zzq(i > 34 ? 59 : 58);
        return zzas.zza(this, (zzyt) zzysVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ void zzh(zzyg zzygVar) {
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final boolean zzi() {
        return true;
    }
}
