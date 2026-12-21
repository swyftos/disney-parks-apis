package com.disney.ix.asset.domain.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GameAssetsRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ \u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/ix/asset/domain/repository/GameAssetsRepository;", "", "gameAssetsRemoteService", "Lcom/disney/ix/asset/domain/service/GameAssetsRemoteService;", "<init>", "(Lcom/disney/ix/asset/domain/service/GameAssetsRemoteService;)V", "getGameAssets", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGameDataAssets", "getAssetFileInfo", "Lcom/disney/ix/asset/domain/model/AssetFile;", "gameId", "", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GameAssetsRepository {
    private final GameAssetsRemoteService gameAssetsRemoteService;

    @Inject
    public GameAssetsRepository(GameAssetsRemoteService gameAssetsRemoteService) {
        Intrinsics.checkNotNullParameter(gameAssetsRemoteService, "gameAssetsRemoteService");
        this.gameAssetsRemoteService = gameAssetsRemoteService;
    }

    public final Object getGameAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        return this.gameAssetsRemoteService.getGameAssets(continuation);
    }

    public final Object getGameDataAssets(Continuation<? super List<GameAssetsVersion>> continuation) {
        return this.gameAssetsRemoteService.getDataAssets(continuation);
    }

    public final Object getAssetFileInfo(String str, String str2, Continuation<? super AssetFile> continuation) {
        return this.gameAssetsRemoteService.getAssetFile(str, str2, continuation);
    }
}
