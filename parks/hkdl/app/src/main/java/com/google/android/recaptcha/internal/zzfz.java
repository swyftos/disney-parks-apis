package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzfz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ x zzc;
    final /* synthetic */ zzhk zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfz(zzgb zzgbVar, x xVar, zzhk zzhkVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgbVar;
        this.zzc = xVar;
        this.zzd = zzhkVar;
        this.zze = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfz(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Exception {
        zzcg zzcgVar;
        zzfz zzfzVar;
        zzcg e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            try {
                ResultKt.throwOnFailure(obj);
                zzfzVar = this;
            } catch (zzcg e2) {
                zzcgVar = e2;
                zzfzVar = this;
                zzfzVar.zzb.zzf = zzdv.zzd;
                zzfzVar.zzc.a(zzcgVar);
            }
        } else {
            ResultKt.throwOnFailure(obj);
            try {
                zzcx zzcxVar = zzcx.zza;
                zzgb zzgbVar = this.zzb;
                zzfw zzfwVar = new zzfw(zzgbVar);
                zzfy zzfyVar = new zzfy(this.zzd, zzgbVar, this.zze, this.zzc, null);
                this.zza = 1;
                zzfzVar = this;
                try {
                    obj = zzcxVar.zzb(zzfwVar, 100L, 1000L, 2.0d, zzfyVar, zzfzVar);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (zzcg e3) {
                    e = e3;
                    zzcgVar = e;
                    zzfzVar.zzb.zzf = zzdv.zzd;
                    zzfzVar.zzc.a(zzcgVar);
                }
            } catch (zzcg e4) {
                e = e4;
                zzfzVar = this;
                zzcgVar = e;
                zzfzVar.zzb.zzf = zzdv.zzd;
                zzfzVar.zzc.a(zzcgVar);
            }
        }
        ((Boolean) obj).getClass();
        return Unit.INSTANCE;
    }
}
