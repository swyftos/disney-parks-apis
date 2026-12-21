package com.go.disney.disneycruise.disneyunchartedadventure.data;

import com.disney.ix.asset.domain.model.Progress;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DuaAssetManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/disneyunchartedadventure/data/DuaAssetManager;", "", "requestAssets", "", "skipFeatureCheck", "", "requestAssetsWithProgress", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/Progress;", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAssets", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DuaAssetManager {
    void removeAssets();

    void requestAssets(boolean skipFeatureCheck);

    Object requestAssetsWithProgress(boolean z, Continuation<? super Flow<? extends Progress>> continuation);

    static /* synthetic */ void requestAssets$default(DuaAssetManager duaAssetManager, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAssets");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        duaAssetManager.requestAssets(z);
    }
}
