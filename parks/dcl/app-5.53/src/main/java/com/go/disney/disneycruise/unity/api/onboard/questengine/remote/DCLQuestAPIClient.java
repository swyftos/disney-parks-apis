package com.go.disney.disneycruise.unity.api.onboard.questengine.remote;

import com.disney.ix.sdk.api.core.exception.IxException;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.go.disney.disneycruise.unity.api.onboard.questengine.data.model.DCLQuestErrorResponse;
import com.go.disney.disneycruise.unity.api.onboard.questengine.data.model.DCLQuestRequest;
import com.go.disney.disneycruise.unity.api.onboard.questengine.data.model.DCLQuestResponse;
import com.go.disney.disneycruise.unity.api.onboard.questengine.data.remote.QuestAPIService;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.Reader;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: DCLQuestAPIClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJZ\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/questengine/remote/DCLQuestAPIClient;", "", "configBaseProxy", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/cache/GuestData;)V", "processQuest", "", "", "eventId", "version", "payload", "headers", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class DCLQuestAPIClient {
    private final ConfigBaseProxy configBaseProxy;
    private final GuestData guestData;
    private final RetrofitHelper retrofitHelper;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient$processQuest$1, reason: invalid class name */
    /* JADX INFO: compiled from: DCLQuestAPIClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient", f = "DCLQuestAPIClient.kt", i = {0}, l = {DelegateType.HEALTH_FORM}, m = "processQuest", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCLQuestAPIClient.this.processQuest(null, null, null, null, this);
        }
    }

    @Inject
    public DCLQuestAPIClient(ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.configBaseProxy = configBaseProxy;
        this.retrofitHelper = retrofitHelper;
        this.guestData = guestData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object processQuest$default(DCLQuestAPIClient dCLQuestAPIClient, String str, String str2, Map map, Map map2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            map2 = null;
        }
        return dCLQuestAPIClient.processQuest(str, str2, map, map2, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.ix.sdk.api.core.exception.IxException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processQuest(String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Continuation<? super Map<String, ? extends Object>> continuation) throws IxException {
        AnonymousClass1 anonymousClass1;
        Object obj;
        String errorMessage;
        String errorType;
        Reader readerCharStream;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objProcessRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objProcessRequest);
            if (map == null) {
                map = MapsKt.emptyMap();
            }
            DCLQuestRequest dCLQuestRequest = new DCLQuestRequest(str, "stormRider", str2, map);
            QuestAPIService questAPIService = (QuestAPIService) this.retrofitHelper.createService(StringUtils.addSlashUrlIfNeeded(this.configBaseProxy.getPlayAssemblyServiceBaseUrl()), QuestAPIService.class);
            String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
            Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
            if (map2 == null) {
                map2 = MapsKt.emptyMap();
            }
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objProcessRequest = questAPIService.processRequest(dCLQuestRequest, authorizationHeaderValue, map2, anonymousClass1);
            if (objProcessRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objProcessRequest);
        }
        Response response = (Response) objProcessRequest;
        int iCode = response.code();
        if (200 <= iCode && iCode < 300) {
            DCLQuestResponse dCLQuestResponse = (DCLQuestResponse) response.body();
            if (dCLQuestResponse != null) {
                return dCLQuestResponse.getPayload();
            }
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            ResponseBody responseBodyErrorBody = response.errorBody();
            obj = Result.constructor-impl((responseBodyErrorBody == null || (readerCharStream = responseBodyErrorBody.charStream()) == null) ? null : (DCLQuestErrorResponse) GsonInstrumentation.fromJson(new Gson(), readerCharStream, DCLQuestErrorResponse.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        DCLQuestErrorResponse dCLQuestErrorResponse = (DCLQuestErrorResponse) (Result.isFailure-impl(obj) ? null : obj);
        int iCode2 = response.code();
        if (dCLQuestErrorResponse == null || (errorMessage = dCLQuestErrorResponse.getErrorMessage()) == null) {
            errorMessage = "No message";
        }
        if (dCLQuestErrorResponse == null || (errorType = dCLQuestErrorResponse.getErrorType()) == null) {
            errorType = "No Details";
        }
        throw new IxException(iCode2, errorMessage, errorType);
    }
}
