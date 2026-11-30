package com.disney.ix.asset.domain.usecase;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DeleteAssetsUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase", f = "DeleteAssetsUseCase.kt", i = {}, l = {16}, m = "invoke-gIAlu-s", n = {}, s = {})
final class DeleteAssetsUseCase$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeleteAssetsUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteAssetsUseCase$invoke$1(DeleteAssetsUseCase deleteAssetsUseCase, Continuation<? super DeleteAssetsUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = deleteAssetsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM3384invokegIAlus = this.this$0.m3384invokegIAlus(null, this);
        return objM3384invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3384invokegIAlus : Result.m7410boximpl(objM3384invokegIAlus);
    }
}
