package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.exception.FetchException;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.disney.ix.asset.domain.repository.GameAssetsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GetAllMissingAssetVersionsUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1", f = "GetAllMissingAssetVersionsUseCase.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGetAllMissingAssetVersionsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAllMissingAssetVersionsUseCase.kt\ncom/disney/ix/asset/domain/usecase/fetch/GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
final class GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends GameAssetsVersion>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GetAllMissingAssetVersionsUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1(GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase, Continuation<? super GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1> continuation) {
        super(2, continuation);
        this.this$0 = getAllMissingAssetVersionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1 getAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1 = new GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1(this.this$0, continuation);
        getAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1.L$0 = obj;
        return getAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends GameAssetsVersion>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<GameAssetsVersion>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<GameAssetsVersion>> continuation) {
        return ((GetAllMissingAssetVersionsUseCase$invoke$2$defDataAssets$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws FetchException {
        Object objM7411constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                GameAssetsRepository gameAssetsRepository = getAllMissingAssetVersionsUseCase.gameAssetsRepository;
                this.label = 1;
                obj = gameAssetsRepository.getGameDataAssets(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM7411constructorimpl = Result.m7411constructorimpl((List) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl == null) {
            return objM7411constructorimpl;
        }
        throw new FetchException("Failed to fetch required data assets: " + thM7414exceptionOrNullimpl.getMessage());
    }
}
