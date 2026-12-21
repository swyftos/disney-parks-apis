package com.disney.ix.asset.domain.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DeleteAssetsUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086B¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/DeleteAssetsUseCase;", "", "<init>", "()V", "invoke", "Lkotlin/Result;", "", "path", "Ljava/io/File;", "invoke-gIAlu-s", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DeleteAssetsUseCase {
    @Inject
    public DeleteAssetsUseCase() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public final Object m996invokegIAlus(File file, Continuation<? super Result<Boolean>> continuation) {
        DeleteAssetsUseCase$invoke$1 deleteAssetsUseCase$invoke$1;
        if (continuation instanceof DeleteAssetsUseCase$invoke$1) {
            deleteAssetsUseCase$invoke$1 = (DeleteAssetsUseCase$invoke$1) continuation;
            int i = deleteAssetsUseCase$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                deleteAssetsUseCase$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                deleteAssetsUseCase$invoke$1 = new DeleteAssetsUseCase$invoke$1(this, continuation);
            }
        } else {
            deleteAssetsUseCase$invoke$1 = new DeleteAssetsUseCase$invoke$1(this, continuation);
        }
        Object objWithContext = deleteAssetsUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = deleteAssetsUseCase$invoke$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            DeleteAssetsUseCase$invoke$2 deleteAssetsUseCase$invoke$2 = new DeleteAssetsUseCase$invoke$2(file, null);
            deleteAssetsUseCase$invoke$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, deleteAssetsUseCase$invoke$2, deleteAssetsUseCase$invoke$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }
}
