package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzlu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlu(zzly zzlyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlyVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzlu zzluVar = new zzlu(this.zzb, continuation);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            if (i != 1) {
                zzhkVar2 = (zzhk) this.zzc;
                ResultKt.throwOnFailure(obj);
            } else {
                zzhkVar = (zzhk) this.zzc;
                ResultKt.throwOnFailure(obj);
            }
            zzly zzlyVar = this.zzb;
            zzlyVar.zza = z.b((f2) null, 1, (Object) null);
            i.d(zzlyVar.zzD().zza(), (CoroutineContext) null, (r0) null, new zzlt(zzhkVar2, zzlyVar, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzhk zzhkVar3 = (zzhk) this.zzc;
        zzdj zzdjVarZzn = this.zzb.zzn();
        zzmc[] zzmcVarArr = {zzmc.zzd, zzmc.zzc, zzmc.zzb};
        this.zzc = zzhkVar3;
        this.zza = 1;
        Object objZzb = zzdjVarZzn.zzb(zzmcVarArr, this);
        if (objZzb != coroutine_suspended) {
            zzhkVar = zzhkVar3;
            obj = objZzb;
        }
        return coroutine_suspended;
        if (((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        zzdj zzdjVarZzn2 = this.zzb.zzn();
        zzmc zzmcVar = zzmc.zzb;
        this.zzc = zzhkVar;
        this.zza = 2;
        if (zzdjVarZzn2.zzc(zzmcVar, this) != coroutine_suspended) {
            zzhkVar2 = zzhkVar;
            zzly zzlyVar2 = this.zzb;
            zzlyVar2.zza = z.b((f2) null, 1, (Object) null);
            i.d(zzlyVar2.zzD().zza(), (CoroutineContext) null, (r0) null, new zzlt(zzhkVar2, zzlyVar2, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
