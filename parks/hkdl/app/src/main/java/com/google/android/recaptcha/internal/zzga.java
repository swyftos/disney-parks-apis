package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzga extends SuspendLambda implements Function2 {
    final /* synthetic */ zzgb zza;
    final /* synthetic */ long zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzga(zzgb zzgbVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zza = zzgbVar;
        this.zzb = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzga zzgaVar = new zzga(this.zza, this.zzb, continuation);
        zzgaVar.zzc = obj;
        return zzgaVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzhk zzhkVar = (zzhk) this.zzc;
        zzgb zzgbVar = this.zza;
        if (Intrinsics.areEqual(zzgbVar.zze(), zzdv.zzb) || Intrinsics.areEqual(zzgbVar.zze(), zzdv.zzc)) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(zzgbVar.zze(), zzdv.zzd) && !zzgb.zzo(zzgbVar, zzgbVar.zzd)) {
            return Unit.INSTANCE;
        }
        zzgbVar.zzf = zzdv.zzc;
        x xVarB = z.b((f2) null, 1, (Object) null);
        zzgbVar.zzb = xVarB;
        i.d(zzgb.zzd(zzgbVar).zza(), (CoroutineContext) null, (r0) null, new zzfz(zzgbVar, xVarB, zzhkVar, this.zzb, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
