package com.go.disney.disneycruise.unity.api.onboard.questengine.data.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.unity.api.onboard.questengine.data.model.DCLQuestRequest;
import com.go.disney.disneycruise.unity.api.onboard.questengine.data.model.DCLQuestResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

/* JADX INFO: compiled from: QuestAPIService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0019\b\u0001\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u000b0\nH§@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/questengine/data/remote/QuestAPIService;", "", "processRequest", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/unity/api/onboard/questengine/data/model/DCLQuestResponse;", "request", "Lcom/go/disney/disneycruise/unity/api/onboard/questengine/data/model/DCLQuestRequest;", "authorization", "", "customHeaders", "", "Lkotlin/jvm/JvmSuppressWildcards;", "(Lcom/go/disney/disneycruise/unity/api/onboard/questengine/data/model/DCLQuestRequest;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface QuestAPIService {
    @POST("events")
    Object processRequest(@Body DCLQuestRequest dCLQuestRequest, @Header(AbstractCBLWebSocket.HEADER_AUTH) String str, @HeaderMap Map<String, Object> map, Continuation<? super Response<DCLQuestResponse>> continuation);
}
