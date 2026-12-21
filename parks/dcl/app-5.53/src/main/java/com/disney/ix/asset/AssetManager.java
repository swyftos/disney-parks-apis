package com.disney.ix.asset;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.exception.FetchException;
import com.disney.ix.asset.domain.model.AssetPathInfo;
import com.disney.ix.asset.domain.model.Progress;
import com.disney.ix.asset.domain.provider.PathProvider;
import com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase;
import com.disney.ix.asset.domain.usecase.GetDataAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: AssetManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0012J \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%¨\u0006&"}, d2 = {"Lcom/disney/ix/asset/AssetManager;", "", "Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchGameAndDataAssetsUseCase;", "asyncFetchGameAndDataAssetsUseCase", "Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsWithProgressUseCase;", "fetchAllRequiredAssetsWithProgressUseCase", "Lcom/disney/ix/asset/domain/usecase/GetGameAssetByNameUseCase;", "getGameAssetByNameUseCase", "Lcom/disney/ix/asset/domain/usecase/GetDataAssetByNameUseCase;", "getDataAssetByNameUseCase", "Lcom/disney/ix/asset/domain/usecase/DeleteAssetsUseCase;", "deleteAssetUseCase", "Lcom/disney/ix/asset/domain/provider/PathProvider;", "activePathProvider", "<init>", "(Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchGameAndDataAssetsUseCase;Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsWithProgressUseCase;Lcom/disney/ix/asset/domain/usecase/GetGameAssetByNameUseCase;Lcom/disney/ix/asset/domain/usecase/GetDataAssetByNameUseCase;Lcom/disney/ix/asset/domain/usecase/DeleteAssetsUseCase;Lcom/disney/ix/asset/domain/provider/PathProvider;)V", "", "fetchRequiredAssets", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/Progress;", "fetchRequiredAssetsWithProgress", "", "gameId", "assetName", "Lcom/disney/ix/asset/domain/model/AssetPathInfo;", "getAssetByName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Result;", "", "removeAssets-IoAF18A", "removeAssets", "Lcom/disney/ix/asset/domain/usecase/fetch/AsyncFetchGameAndDataAssetsUseCase;", "Lcom/disney/ix/asset/domain/usecase/fetch/FetchAllRequiredAssetsWithProgressUseCase;", "Lcom/disney/ix/asset/domain/usecase/GetGameAssetByNameUseCase;", "Lcom/disney/ix/asset/domain/usecase/GetDataAssetByNameUseCase;", "Lcom/disney/ix/asset/domain/usecase/DeleteAssetsUseCase;", "Lcom/disney/ix/asset/domain/provider/PathProvider;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AssetManager {
    private final PathProvider activePathProvider;
    private final AsyncFetchGameAndDataAssetsUseCase asyncFetchGameAndDataAssetsUseCase;
    private final DeleteAssetsUseCase deleteAssetUseCase;
    private final FetchAllRequiredAssetsWithProgressUseCase fetchAllRequiredAssetsWithProgressUseCase;
    private final GetDataAssetByNameUseCase getDataAssetByNameUseCase;
    private final GetGameAssetByNameUseCase getGameAssetByNameUseCase;

    @Inject
    public AssetManager(AsyncFetchGameAndDataAssetsUseCase asyncFetchGameAndDataAssetsUseCase, FetchAllRequiredAssetsWithProgressUseCase fetchAllRequiredAssetsWithProgressUseCase, GetGameAssetByNameUseCase getGameAssetByNameUseCase, GetDataAssetByNameUseCase getDataAssetByNameUseCase, DeleteAssetsUseCase deleteAssetsUseCase, PathProvider pathProvider) {
        Intrinsics.checkNotNullParameter(asyncFetchGameAndDataAssetsUseCase, "asyncFetchGameAndDataAssetsUseCase");
        Intrinsics.checkNotNullParameter(fetchAllRequiredAssetsWithProgressUseCase, "fetchAllRequiredAssetsWithProgressUseCase");
        Intrinsics.checkNotNullParameter(getGameAssetByNameUseCase, "getGameAssetByNameUseCase");
        Intrinsics.checkNotNullParameter(getDataAssetByNameUseCase, "getDataAssetByNameUseCase");
        Intrinsics.checkNotNullParameter(deleteAssetsUseCase, "deleteAssetUseCase");
        Intrinsics.checkNotNullParameter(pathProvider, "activePathProvider");
        this.asyncFetchGameAndDataAssetsUseCase = asyncFetchGameAndDataAssetsUseCase;
        this.fetchAllRequiredAssetsWithProgressUseCase = fetchAllRequiredAssetsWithProgressUseCase;
        this.getGameAssetByNameUseCase = getGameAssetByNameUseCase;
        this.getDataAssetByNameUseCase = getDataAssetByNameUseCase;
        this.deleteAssetUseCase = deleteAssetsUseCase;
        this.activePathProvider = pathProvider;
    }

    public final Object fetchRequiredAssets(Continuation<? super Unit> continuation) {
        Object objInvoke = this.asyncFetchGameAndDataAssetsUseCase.invoke(continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    public final Object fetchRequiredAssetsWithProgress(Continuation<? super Flow<? extends Progress>> continuation) {
        return this.fetchAllRequiredAssetsWithProgressUseCase.invoke(continuation);
    }

    public final Object getAssetByName(String str, String str2, Continuation<? super AssetPathInfo> continuation) throws FetchException {
        return this.getGameAssetByNameUseCase.invoke(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: removeAssets-IoAF18A, reason: not valid java name */
    public final Object m995removeAssetsIoAF18A(Continuation<? super Result<Boolean>> continuation) {
        AssetManager$removeAssets$1 assetManager$removeAssets$1;
        if (continuation instanceof AssetManager$removeAssets$1) {
            assetManager$removeAssets$1 = (AssetManager$removeAssets$1) continuation;
            int i = assetManager$removeAssets$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                assetManager$removeAssets$1.label = i - Integer.MIN_VALUE;
            } else {
                assetManager$removeAssets$1 = new AssetManager$removeAssets$1(this, continuation);
            }
        } else {
            assetManager$removeAssets$1 = new AssetManager$removeAssets$1(this, continuation);
        }
        Object obj = assetManager$removeAssets$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = assetManager$removeAssets$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        DeleteAssetsUseCase deleteAssetsUseCase = this.deleteAssetUseCase;
        File path = this.activePathProvider.getPath();
        assetManager$removeAssets$1.label = 1;
        Object objM996invokegIAlus = deleteAssetsUseCase.m996invokegIAlus(path, assetManager$removeAssets$1);
        return objM996invokegIAlus == coroutine_suspended ? coroutine_suspended : objM996invokegIAlus;
    }
}
