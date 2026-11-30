package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzcw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Function1 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzcw(int i, long j, long j2, double d, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.zzb = function1;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        Function1 function1 = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object objZza = zzcxVar.zza(20, 100L, 1000L, 2.0d, function1, this);
        return objZza == coroutine_suspended ? coroutine_suspended : objZza;
    }
}
