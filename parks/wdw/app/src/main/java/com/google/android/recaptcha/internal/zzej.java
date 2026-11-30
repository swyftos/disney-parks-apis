package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
final class zzej extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzeq zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzej(zzeq zzeqVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzeqVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo189executegIAlus = this.zzb.mo189executegIAlus(null, this);
        return objMo189executegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo189executegIAlus : Result.box-impl(objMo189executegIAlus);
    }
}
