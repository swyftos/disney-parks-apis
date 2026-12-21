package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.PlayRemoteConfigDto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: compiled from: PlayRemoteConfigApiService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/PlayRemoteConfigApiService;", "", "getData", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/PlayRemoteConfigDto;", "path", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface PlayRemoteConfigApiService {
    @GET
    Object getData(@Url String str, Continuation<? super Response<PlayRemoteConfigDto>> continuation);
}
