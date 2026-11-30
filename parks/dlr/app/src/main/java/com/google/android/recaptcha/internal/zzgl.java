package com.google.android.recaptcha.internal;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzgl {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final String zzb = UUID.randomUUID().toString();

    @NotNull
    public static final String zza() {
        return zzb;
    }

    public static final void zzb(@NotNull zzwk zzwkVar, @NotNull String str, @Nullable zzwa zzwaVar) {
        int i = zzby.zza;
        Lazy lazy = LazyKt.lazy(zzgi.zza);
        Lazy lazy2 = LazyKt.lazy(zzgj.zza);
        if (zzwaVar != null) {
            zzwkVar.zzt(zzwaVar);
        }
        for (zzca zzcaVar : ((zzcc) LazyKt.lazy(zzgk.zza).getValue()).zza()) {
            zzwkVar.zzq(0);
        }
        if (zzwkVar.zzz()) {
            int i2 = zzco.zza;
            zzco.zza(zzwkVar.zze() + 20000, zzwkVar.zzf() * 1000);
        } else {
            int i3 = zzco.zza;
            int iZzD = zzwkVar.zzD();
            zzco.zza(zzwl.zza(iZzD) + 10000, zzwkVar.zzf() * 1000);
        }
        zzwkVar.zzv(((zzgh) lazy.getValue()).zza(str));
        zzzl zzzlVarZzi = zzzm.zzi();
        zzzlVarZzi.zze(zzwkVar);
        ((zzgs) lazy2.getValue()).zza((zzzm) zzzlVarZzi.zzk());
    }
}
