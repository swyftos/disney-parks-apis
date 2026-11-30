package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzei extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzeq zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzei(zzeq zzeqVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzeqVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo287execute0E7RQCE = this.zzb.mo287execute0E7RQCE(null, 0L, this);
        return objMo287execute0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo287execute0E7RQCE : Result.box-impl(objMo287execute0E7RQCE);
    }
}
