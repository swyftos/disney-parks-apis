package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.domain.usecase.GetOlciCopiesUseCase", f = "GetOlciCopiesUseCase.kt", i = {}, l = {26}, m = "invoke-IoAF18A", n = {}, s = {}, v = 1)
final class GetOlciCopiesUseCase$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetOlciCopiesUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetOlciCopiesUseCase$invoke$1(GetOlciCopiesUseCase getOlciCopiesUseCase, Continuation<? super GetOlciCopiesUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getOlciCopiesUseCase;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM143invokeIoAF18A = this.this$0.m143invokeIoAF18A(this);
        return objM143invokeIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM143invokeIoAF18A : Result.box-impl(objM143invokeIoAF18A);
    }
}
