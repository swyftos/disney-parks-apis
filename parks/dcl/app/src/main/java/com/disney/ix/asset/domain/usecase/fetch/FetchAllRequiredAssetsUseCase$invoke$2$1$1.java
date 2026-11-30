package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.model.AssetFile;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FetchAllRequiredAssetsUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsUseCase$invoke$2$1$1", f = "FetchAllRequiredAssetsUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FetchAllRequiredAssetsUseCase$invoke$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ AssetFile $asset;
    final /* synthetic */ File $destination;
    int label;
    final /* synthetic */ FetchAllRequiredAssetsUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FetchAllRequiredAssetsUseCase$invoke$2$1$1(FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, File file, AssetFile assetFile, Continuation<? super FetchAllRequiredAssetsUseCase$invoke$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fetchAllRequiredAssetsUseCase;
        this.$destination = file;
        this.$asset = assetFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FetchAllRequiredAssetsUseCase$invoke$2$1$1(this.this$0, this.$destination, this.$asset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((FetchAllRequiredAssetsUseCase$invoke$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!this.this$0.isValidAssetUseCase.invoke(new File(this.$destination, this.$asset.getFileName()), this.$asset.getFileSha256()));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
