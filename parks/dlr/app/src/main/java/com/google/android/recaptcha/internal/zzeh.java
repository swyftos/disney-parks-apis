package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.recaptcha.RecaptchaException;
import gn0.a;
import gn0.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzeh {

    @NotNull
    private final Application zza;

    @NotNull
    private final a zzb = g.b(false, 1, (Object) null);

    @Nullable
    private zzeq zzc;

    @NotNull
    private final Lazy zzd;

    public zzeh(@NotNull Application application) {
        this.zza = application;
        int i = zzby.zza;
        this.zzd = LazyKt.lazy(zzef.zza);
        zzdp.zza(application);
    }

    public static /* synthetic */ Object zzd(zzeh zzehVar, String str, long j, zzdw zzdwVar, zzdq zzdqVar, Continuation continuation, int i, Object obj) throws k3, RecaptchaException, ApiException {
        if ((i & 8) != 0) {
            zzdqVar = zzdq.zza;
        }
        zzdq zzdqVar2 = zzdqVar;
        if ((i & 2) != 0) {
            j = 10000;
        }
        return zzehVar.zzc(str, j, null, zzdqVar2, continuation);
    }

    public static final /* synthetic */ void zzf(zzeh zzehVar, long j) throws zzcg {
        if (j < 5000) {
            throw new zzcg(zzce.zzj, zzcd.zzI, null, null, 12, null);
        }
        if (androidx.core.content.a.checkSelfPermission(zzehVar.zza, "android.permission.INTERNET") == 0) {
            return;
        }
        throw new zzcg(zzce.zzc, zzcd.zzao, null, null, 12, null);
    }

    @NotNull
    public final zzcr zza() {
        return (zzcr) this.zzd.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Nullable
    public final Object zzc(@NotNull String str, long j, @Nullable zzdw zzdwVar, @NotNull zzdq zzdqVar, @NotNull Continuation continuation) throws Throwable {
        zzea zzeaVar;
        String str2;
        zzdq zzdqVar2;
        long j2;
        a aVar;
        a aVar2;
        int i;
        int i2;
        if (continuation instanceof zzea) {
            zzeaVar = (zzea) continuation;
            int i3 = zzeaVar.zzg;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzeaVar.zzg = i3 - Integer.MIN_VALUE;
            } else {
                zzeaVar = new zzea(this, continuation);
            }
        } else {
            zzeaVar = new zzea(this, continuation);
        }
        zzea zzeaVar2 = zzeaVar;
        Object objInvoke = zzeaVar2.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzeaVar2.zzg;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                a aVar3 = this.zzb;
                str2 = str;
                zzeaVar2.zza = str2;
                zzeaVar2.zzb = null;
                zzdqVar2 = zzdqVar;
                zzeaVar2.zzh = zzdqVar2;
                zzeaVar2.zzc = aVar3;
                j2 = j;
                zzeaVar2.zzd = j2;
                zzeaVar2.zzg = 1;
                if (aVar3.q((Object) null, zzeaVar2) != coroutine_suspended) {
                    aVar = aVar3;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) zzeaVar2.zza;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    zzeq zzeqVar = (zzeq) objInvoke;
                    aVar2.u((Object) null);
                    return zzeqVar;
                } catch (Throwable th) {
                    th = th;
                    aVar2.u((Object) null);
                    throw th;
                }
            }
            long j3 = zzeaVar2.zzd;
            a aVar4 = (a) zzeaVar2.zzc;
            zzdq zzdqVar3 = zzeaVar2.zzh;
            String str3 = (String) zzeaVar2.zza;
            ResultKt.throwOnFailure(objInvoke);
            aVar = aVar4;
            zzdqVar2 = zzdqVar3;
            str2 = str3;
            j2 = j3;
            if (!Intrinsics.areEqual(zzdqVar2, zzdq.zza)) {
                if (Intrinsics.areEqual(zzdqVar2, zzdq.zzb)) {
                    i2 = 4;
                } else {
                    i = 2;
                }
                zzed zzedVar = new zzed(this, str2, null, zzdqVar2, j2, null);
                zzeaVar2.zza = aVar;
                zzeaVar2.zzb = null;
                zzeaVar2.zzh = null;
                zzeaVar2.zzc = null;
                zzeaVar2.zzg = 2;
                objInvoke = zzedVar.invoke(new zzhh(str2, i), zzeaVar2);
                if (objInvoke != coroutine_suspended) {
                    aVar2 = aVar;
                    zzeq zzeqVar2 = (zzeq) objInvoke;
                    aVar2.u((Object) null);
                    return zzeqVar2;
                }
                return coroutine_suspended;
            }
            i2 = 3;
            i = i2;
            zzed zzedVar2 = new zzed(this, str2, null, zzdqVar2, j2, null);
            zzeaVar2.zza = aVar;
            zzeaVar2.zzb = null;
            zzeaVar2.zzh = null;
            zzeaVar2.zzc = null;
            zzeaVar2.zzg = 2;
            objInvoke = zzedVar2.invoke(new zzhh(str2, i), zzeaVar2);
            if (objInvoke != coroutine_suspended) {
                aVar2 = aVar;
                zzeq zzeqVar3 = (zzeq) objInvoke;
                aVar2.u((Object) null);
                return zzeqVar3;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            aVar2.u((Object) null);
            throw th;
        }
    }
}
