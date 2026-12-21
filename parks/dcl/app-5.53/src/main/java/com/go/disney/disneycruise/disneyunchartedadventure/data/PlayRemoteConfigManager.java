package com.go.disney.disneycruise.disneyunchartedadventure.data;

import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PlayRemoteConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0004\b\t\u0010\bJ \u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH¦@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH¦@¢\u0006\u0004\b\u000f\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "", "", "fetchPlayRemoteConfig", "()V", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "getGameAssets", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGameDataAssets", "", AnalyticsConstants.CASTAWAY_ID, "dataType", "getAvatarDataElementUrl", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAvatarDataElementUrl", "updateAvatarItemSeenUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface PlayRemoteConfigManager {
    void fetchPlayRemoteConfig();

    Object getAvatarDataElementUrl(String str, String str2, Continuation<? super String> continuation);

    Object getGameAssets(Continuation<? super List<GameAssetsVersion>> continuation);

    Object getGameDataAssets(Continuation<? super List<GameAssetsVersion>> continuation);

    Object updateAvatarDataElementUrl(String str, String str2, Continuation<? super String> continuation);

    Object updateAvatarItemSeenUrl(String str, Continuation<? super String> continuation);
}
