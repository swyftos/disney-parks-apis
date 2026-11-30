package com.google.android.recaptcha.internal;

import android.app.Application;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import java.nio.charset.StandardCharsets;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzba implements zzar {

    @NotNull
    private final zzbo zza;

    @NotNull
    private final zzda zzb;
    private boolean zzc;

    @NotNull
    private String zzd;

    @NotNull
    private final Lazy zze;

    /* JADX WARN: Multi-variable type inference failed */
    public zzba() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ Application zzb(zzba zzbaVar) {
        return (Application) zzbaVar.zze.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzp(zzqm zzqmVar) {
        zzpp zzppVarZzg = zzpp.zzg();
        byte[] bArrZzo = zzqmVar.zzo();
        byte[] bArrZzd = zzpg.zza().zza(zzppVarZzg.zzi(bArrZzo, 0, bArrZzo.length), StandardCharsets.UTF_8).zzd();
        zzqm zzqmVarZzl = zzqm.zzl(bArrZzd, 0, bArrZzd.length);
        zzpp zzppVarZzh = zzpp.zzh();
        byte[] bArrZzo2 = zzqmVarZzl.zzo();
        return zzppVarZzh.zzi(bArrZzo2, 0, bArrZzo2.length);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final int zza() {
        return 2;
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
        return new zzhg(new zzax(this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzar
    @Nullable
    public final Object zzf(@NotNull zzxp zzxpVar, @NotNull Continuation continuation) {
        return new zzhg(new zzay(this, zzxpVar, null));
    }

    @Override // com.google.android.recaptcha.internal.zzar
    @Nullable
    public final Object zzg(@NotNull Exception exc, @NotNull Continuation continuation) {
        int i;
        Throwable cause = exc.getCause();
        Object obj = exc;
        if (cause != null) {
            obj = cause;
        }
        if (obj instanceof StandardIntegrityException) {
            int errorCode = ((StandardIntegrityException) obj).getErrorCode();
            if (errorCode == -100) {
                i = 44;
            } else if (errorCode == -12) {
                i = 39;
            } else if (errorCode == -3) {
                i = 30;
            } else if (errorCode == -2) {
                i = 29;
            } else if (errorCode != -1) {
                switch (errorCode) {
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        i = 54;
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        i = 53;
                        break;
                    case -17:
                        i = 52;
                        break;
                    case -16:
                        i = 43;
                        break;
                    case -15:
                        i = 42;
                        break;
                    case -14:
                        i = 41;
                        break;
                    default:
                        switch (errorCode) {
                            case -9:
                                i = 36;
                                break;
                            case -8:
                                i = 35;
                                break;
                            case -7:
                                i = 34;
                                break;
                            case -6:
                                i = 33;
                                break;
                            case -5:
                                i = 32;
                                break;
                            default:
                                i = 2;
                                break;
                        }
                        break;
                }
            } else {
                i = 28;
            }
        } else {
            i = 45;
        }
        zzys zzysVarZzf = zzyt.zzf();
        zzysVarZzf.zzq(i);
        zzysVarZzf.zzr(15);
        return zzas.zza(this, (zzyt) zzysVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final void zzh(@NotNull zzyg zzygVar) {
        this.zzd = zzp(zzygVar.zzf());
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final boolean zzi() {
        return this.zzc;
    }

    public final void zzo(boolean z) {
        this.zzc = false;
    }

    public zzba(@NotNull zzbo zzboVar, @NotNull zzda zzdaVar) {
        this.zza = zzboVar;
        this.zzb = zzdaVar;
        this.zzc = true;
        this.zzd = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        int i = zzby.zza;
        this.zze = LazyKt.lazy(zzaz.zza);
    }

    public /* synthetic */ zzba(zzbo zzboVar, zzda zzdaVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(new zzbo(28800000L), new zzcz(GoogleApiAvailabilityLight.getInstance()));
    }
}
