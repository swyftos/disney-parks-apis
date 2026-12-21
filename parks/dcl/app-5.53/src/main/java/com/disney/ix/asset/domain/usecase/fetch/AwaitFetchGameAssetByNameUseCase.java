package com.disney.ix.asset.domain.usecase.fetch;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.exception.AssetNotFoundException;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.DownloadResult;
import com.disney.ix.asset.domain.repository.GameAssetsRepository;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AwaitFetchGameAssetByNameUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086B¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/AwaitFetchGameAssetByNameUseCase;", "", "gameAssetsRepository", "Lcom/disney/ix/asset/domain/repository/GameAssetsRepository;", "resolveActiveAssetPathUseCase", "Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;", "fetchAssetUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/AwaitFetchAssetUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/repository/GameAssetsRepository;Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;Lcom/disney/ix/asset/domain/usecase/fetch/AwaitFetchAssetUseCase;)V", "invoke", "Lcom/disney/ix/asset/domain/model/DownloadResult;", "gameId", "", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AwaitFetchGameAssetByNameUseCase {
    private final AwaitFetchAssetUseCase fetchAssetUseCase;
    private final GameAssetsRepository gameAssetsRepository;
    private final ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase;

    @Inject
    public AwaitFetchGameAssetByNameUseCase(GameAssetsRepository gameAssetsRepository, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase, AwaitFetchAssetUseCase awaitFetchAssetUseCase) {
        Intrinsics.checkNotNullParameter(gameAssetsRepository, "gameAssetsRepository");
        Intrinsics.checkNotNullParameter(resolveActiveAssetPathUseCase, "resolveActiveAssetPathUseCase");
        Intrinsics.checkNotNullParameter(awaitFetchAssetUseCase, "fetchAssetUseCase");
        this.gameAssetsRepository = gameAssetsRepository;
        this.resolveActiveAssetPathUseCase = resolveActiveAssetPathUseCase;
        this.fetchAssetUseCase = awaitFetchAssetUseCase;
    }

    /* JADX INFO: renamed from: com.disney.ix.asset.domain.usecase.fetch.AwaitFetchGameAssetByNameUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AwaitFetchGameAssetByNameUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/ix/asset/domain/model/DownloadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.asset.domain.usecase.fetch.AwaitFetchGameAssetByNameUseCase$invoke$2", f = "AwaitFetchGameAssetByNameUseCase.kt", i = {}, l = {29, 33}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadResult>, Object> {
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $gameId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$gameId = str;
            this.$fileName = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AwaitFetchGameAssetByNameUseCase.this.new AnonymousClass2(this.$gameId, this.$fileName, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DownloadResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws AssetNotFoundException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GameAssetsRepository gameAssetsRepository = AwaitFetchGameAssetByNameUseCase.this.gameAssetsRepository;
                String str = this.$gameId;
                String str2 = this.$fileName;
                this.label = 1;
                obj = gameAssetsRepository.getAssetFileInfo(str, str2, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AssetFile assetFile = (AssetFile) obj;
            if (assetFile != null) {
                File fileInvoke = AwaitFetchGameAssetByNameUseCase.this.resolveActiveAssetPathUseCase.invoke(this.$gameId);
                AwaitFetchAssetUseCase awaitFetchAssetUseCase = AwaitFetchGameAssetByNameUseCase.this.fetchAssetUseCase;
                this.label = 2;
                Object objInvoke = awaitFetchAssetUseCase.invoke(assetFile, fileInvoke, this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }
            throw new AssetNotFoundException("Unable to find asset in repository");
        }
    }

    public final Object invoke(String str, String str2, Continuation<? super DownloadResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }
}
