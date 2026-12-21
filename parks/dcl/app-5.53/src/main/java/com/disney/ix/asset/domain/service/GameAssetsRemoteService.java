package com.disney.ix.asset.domain.service;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GameAssetsRemoteService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/ix/asset/domain/service/GameAssetsRemoteService;", "", "getGameAssets", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataAssets", "getAssetFile", "Lcom/disney/ix/asset/domain/model/AssetFile;", "gameId", "", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface GameAssetsRemoteService {
    Object getAssetFile(String str, String str2, Continuation<? super AssetFile> continuation);

    Object getDataAssets(Continuation<? super List<GameAssetsVersion>> continuation);

    Object getGameAssets(Continuation<? super List<GameAssetsVersion>> continuation);
}
