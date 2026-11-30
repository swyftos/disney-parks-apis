package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzfy extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ x zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, x xVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = xVar;
    }

    public final Continuation create(Continuation continuation) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object objZze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        return objZze == coroutine_suspended ? coroutine_suspended : objZze;
    }
}
