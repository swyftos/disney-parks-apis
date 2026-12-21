package com.disney.ix.asset.domain.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DeleteAssetsUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM996invokegIAlus = this.this$0.m996invokegIAlus(null, this);
        return objM996invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM996invokegIAlus : Result.m1380boximpl(objM996invokegIAlus);
    }
}
