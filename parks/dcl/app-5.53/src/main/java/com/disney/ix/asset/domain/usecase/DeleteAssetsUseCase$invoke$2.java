package com.disney.ix.asset.domain.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeleteAssetsUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase$invoke$2", f = "DeleteAssetsUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DeleteAssetsUseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {
    final /* synthetic */ File $path;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteAssetsUseCase$invoke$2(File file, Continuation<? super DeleteAssetsUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.$path = file;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeleteAssetsUseCase$invoke$2 deleteAssetsUseCase$invoke$2 = new DeleteAssetsUseCase$invoke$2(this.$path, continuation);
        deleteAssetsUseCase$invoke$2.L$0 = obj;
        return deleteAssetsUseCase$invoke$2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object objM1381constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File file = this.$path;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(Boxing.boxBoolean(FilesKt.deleteRecursively(file)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m1380boximpl(objM1381constructorimpl);
    }
}
