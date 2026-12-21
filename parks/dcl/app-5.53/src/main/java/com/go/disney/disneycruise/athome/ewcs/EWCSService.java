package com.go.disney.disneycruise.athome.ewcs;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ConsentTokenData;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.google.android.gms.actions.SearchIntents;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: EWCSService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EWCSService;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenProvider;", "okHttpClient", "Lokhttp3/OkHttpClient;", "gson", "Lcom/google/gson/Gson;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "<init>", "(Lokhttp3/OkHttpClient;Lcom/google/gson/Gson;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "clientId", "", "getClientId", "()Ljava/lang/String;", "clientId$delegate", "Lkotlin/Lazy;", "getConsentToken", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", AnalyticsConstants.KEY_SWID, "accessToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildRequestBody", "Lokhttp3/RequestBody;", "buildRequest", "Lokhttp3/Request;", "body", "resolveEndpoint", "handleResponse", "response", "Lokhttp3/Response;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class EWCSService implements ConsentTokenProvider {
    public static final String MUTATION_QUERY = "mutation createOneTrustToken($input: CreateOneTrustTokenInput!) { createOneTrustToken(input: $input) { id idType oneTrustToken } }";
    public static final String OPERATION_NAME = "createOneTrustToken";
    public static final String PROD_ENDPOINT = "https://login.disney.com/api/graphql";
    public static final String QA_ENDPOINT = "https://login-qa.disney.com/api/graphql";
    private static final String RELEASE_BUILD_TYPE = "release";
    private final AtHomeConfigPreference atHomeConfigPreference;

    /* JADX INFO: renamed from: clientId$delegate, reason: from kotlin metadata */
    private final Lazy clientId;
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final Gson gson;
    private final OkHttpClient okHttpClient;
    private final ParkAppConfiguration parkAppConfiguration;
    public static final int $stable = 8;
    private static final MediaType JSON_MEDIA_TYPE = MediaType.Companion.get("application/json; charset=utf-8");

    public EWCSService(OkHttpClient okHttpClient, Gson gson, CoroutineDispatcherProvider coroutineDispatcherProvider, ParkAppConfiguration parkAppConfiguration, AtHomeConfigPreference atHomeConfigPreference) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(coroutineDispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        this.okHttpClient = okHttpClient;
        this.gson = gson;
        this.dispatcherProvider = coroutineDispatcherProvider;
        this.parkAppConfiguration = parkAppConfiguration;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.clientId = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.athome.ewcs.EWCSService$$ExternalSyntheticLambda0
            public final Object invoke() {
                return EWCSService.clientId_delegate$lambda$0(this.f$0);
            }
        });
    }

    private final String getClientId() {
        return (String) this.clientId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String clientId_delegate$lambda$0(EWCSService eWCSService) {
        String oneIdClientId = eWCSService.atHomeConfigPreference.getOneIdClientId();
        return oneIdClientId == null ? "" : oneIdClientId;
    }

    @Override // com.go.disney.disneycruise.athome.ewcs.ConsentTokenProvider
    public Object getConsentToken(String str, String str2, Continuation<? super ConsentTokenResult> continuation) {
        if (str.length() == 0) {
            return new ConsentTokenResult.InvalidResponseError("SWID is empty");
        }
        if (str2.length() == 0) {
            return new ConsentTokenResult.InvalidResponseError("Access token is empty");
        }
        return BuildersKt.withContext(this.dispatcherProvider.getIo(), new AnonymousClass2(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.ewcs.EWCSService$getConsentToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: EWCSService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.ewcs.EWCSService$getConsentToken$2", f = "EWCSService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ConsentTokenResult>, Object> {
        final /* synthetic */ String $accessToken;
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$swid = str;
            this.$accessToken = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EWCSService.this.new AnonymousClass2(this.$swid, this.$accessToken, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ConsentTokenResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    Request requestBuildRequest = EWCSService.this.buildRequest(EWCSService.this.buildRequestBody(this.$swid), this.$accessToken);
                    OkHttpClient okHttpClient = EWCSService.this.okHttpClient;
                    return EWCSService.this.handleResponse((okHttpClient == null ? okHttpClient.newCall(requestBuildRequest) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuildRequest)).execute());
                } catch (JsonSyntaxException e) {
                    return new ConsentTokenResult.InvalidResponseError("Failed to parse response: " + e.getMessage());
                } catch (IOException e2) {
                    return new ConsentTokenResult.NetworkError(e2);
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RequestBody buildRequestBody(String swid) {
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(SearchIntents.EXTRA_QUERY, MUTATION_QUERY), TuplesKt.to("variables", MapsKt.mapOf(TuplesKt.to("input", MapsKt.mapOf(TuplesKt.to(AnalyticsConstants.KEY_SWID, swid))))), TuplesKt.to("operationName", OPERATION_NAME)});
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(mapMapOf) : GsonInstrumentation.toJson(gson, mapMapOf);
        RequestBody.Companion companion = RequestBody.Companion;
        Intrinsics.checkNotNull(json);
        return companion.create(json, JSON_MEDIA_TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request buildRequest(RequestBody body, String accessToken) {
        Request.Builder builderHeader = new Request.Builder().url(resolveEndpoint()).post(body).header("Content-Type", "application/json").header("Authorization", "Bearer " + accessToken).header("X-Disney-Identity-Client-Id", getClientId());
        return builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader);
    }

    private final String resolveEndpoint() {
        return Intrinsics.areEqual("release", this.parkAppConfiguration.getAppBuildInfo()) ? PROD_ENDPOINT : QA_ENDPOINT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConsentTokenResult handleResponse(Response response) {
        String strString;
        CreateOneTrustTokenResponse createOneTrustToken;
        int iCode = response.code();
        if (400 <= iCode && iCode < 600) {
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody != null) {
                responseBodyBody.close();
            }
            return new ConsentTokenResult.HttpError(iCode, null, 2, null);
        }
        ResponseBody responseBodyBody2 = response.body();
        if (responseBodyBody2 == null || (strString = responseBodyBody2.string()) == null) {
            return new ConsentTokenResult.InvalidResponseError("Response body is null");
        }
        try {
            Gson gson = this.gson;
            GraphQLResponse graphQLResponse = (GraphQLResponse) (gson == null ? gson.fromJson(strString, GraphQLResponse.class) : GsonInstrumentation.fromJson(gson, strString, GraphQLResponse.class));
            if (graphQLResponse == null) {
                return new ConsentTokenResult.InvalidResponseError("Parsed response is null");
            }
            List<GraphQLErrorItem> errors = graphQLResponse.getErrors();
            List<GraphQLErrorItem> list = errors;
            if (list != null && !list.isEmpty()) {
                String message = ((GraphQLErrorItem) CollectionsKt.first(errors)).getMessage();
                if (message == null) {
                    message = "Unknown GraphQL error";
                }
                return new ConsentTokenResult.InvalidResponseError("GraphQL error: " + message);
            }
            ResponseData data = graphQLResponse.getData();
            if (data == null || (createOneTrustToken = data.getCreateOneTrustToken()) == null) {
                return new ConsentTokenResult.InvalidResponseError("Missing data.createOneTrustToken in response");
            }
            String oneTrustToken = createOneTrustToken.getOneTrustToken();
            if (oneTrustToken == null || StringsKt.isBlank(oneTrustToken)) {
                return new ConsentTokenResult.InvalidResponseError("oneTrustToken is null or blank");
            }
            String id = createOneTrustToken.getId();
            if (id == null) {
                id = "";
            }
            String idType = createOneTrustToken.getIdType();
            return new ConsentTokenResult.Success(new ConsentTokenData(oneTrustToken, id, idType != null ? idType : ""));
        } catch (JsonSyntaxException e) {
            return new ConsentTokenResult.InvalidResponseError("Failed to parse response: " + e.getMessage());
        }
    }
}
