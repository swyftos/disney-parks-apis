package com.go.disney.disneycruise.athome.remote;

import android.net.Uri;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.network.FileServiceDecoder;
import com.go.disney.disneycruise.athome.network.NetworkExtensionsKt;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.google.gson.JsonElement;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeApiClientImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0096@¢\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00112\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClientImpl;", "Lcom/go/disney/disneycruise/athome/remote/AtHomeApiClient;", "dclApiClientHelper", "Lcom/go/disney/disneycruise/athome/network/DclApiClientHelper;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "environment", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "requestMetricsAnalytics", "Lcom/go/disney/disneycruise/analytics/RequestMetricsAnalytics;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/athome/network/DclApiClientHelper;Lcom/go/disney/disneycruise/util/ApiHeaderProvider;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/analytics/RequestMetricsAnalytics;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getExploreHome", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/google/gson/JsonElement;", "shipName", "", "getContentPage", "contentId", "reservationId", "getMagicBandGuidePage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadFolioGjePdf", "Ljava/io/InputStream;", "endpoint", "confirmationNumber", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeApiClientImpl implements AtHomeApiClient {
    private static final String EXPLORE_BASE_URL = "dclm-reservation-svc/screens/explore";
    private static final String EXPLORE_HOME_PATH_PARAM = "home";
    private final ApiHeaderProvider apiHeaderProvider;
    private final DclApiClientHelper dclApiClientHelper;
    private final CoroutineDispatcher dispatcher;
    private final AtHomeConfigPreference environment;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RequestMetricsAnalytics requestMetricsAnalytics;
    public static final int $stable = 8;

    public AtHomeApiClientImpl(DclApiClientHelper dclApiClientHelper, ApiHeaderProvider apiHeaderProvider, AtHomeConfigPreference atHomeConfigPreference, RequestMetricsAnalytics requestMetricsAnalytics, ParkAppConfiguration parkAppConfiguration, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(dclApiClientHelper, "dclApiClientHelper");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "environment");
        Intrinsics.checkNotNullParameter(requestMetricsAnalytics, "requestMetricsAnalytics");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.dclApiClientHelper = dclApiClientHelper;
        this.apiHeaderProvider = apiHeaderProvider;
        this.environment = atHomeConfigPreference;
        this.requestMetricsAnalytics = requestMetricsAnalytics;
        this.parkAppConfiguration = parkAppConfiguration;
        this.dispatcher = coroutineDispatcher;
    }

    public /* synthetic */ AtHomeApiClientImpl(DclApiClientHelper dclApiClientHelper, ApiHeaderProvider apiHeaderProvider, AtHomeConfigPreference atHomeConfigPreference, RequestMetricsAnalytics requestMetricsAnalytics, ParkAppConfiguration parkAppConfiguration, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dclApiClientHelper, apiHeaderProvider, atHomeConfigPreference, requestMetricsAnalytics, parkAppConfiguration, (i & 32) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    @Override // com.go.disney.disneycruise.athome.remote.AtHomeApiClient
    public Resource<JsonElement> getExploreHome(String shipName) {
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        String string = Uri.parse(this.environment.getBaseDCLMReservationServiceV2Url()).buildUpon().appendEncodedPath(EXPLORE_BASE_URL).appendPath(shipName).appendPath(EXPLORE_HOME_PATH_PARAM).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        try {
            return new Resource.Success((JsonElement) DclApiClientHelper.get$default(this.dclApiClientHelper, string, JsonElement.class, false, 4, null).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).acceptsJson().setJsonContentType().execute().getPayload());
        } catch (Exception e) {
            RequestMetricsAnalytics requestMetricsAnalytics = this.requestMetricsAnalytics;
            Intrinsics.checkNotNull(conversationId);
            Intrinsics.checkNotNull(correlationId);
            RequestMetricsAnalytics.recordFailCall$default(requestMetricsAnalytics, conversationId, correlationId, string, NetworkExtensionsKt.getHttpClientErrorCode(e), e.getLocalizedMessage(), null, 32, null);
            return new Resource.Error(null, 1, null);
        }
    }

    @Override // com.go.disney.disneycruise.athome.remote.AtHomeApiClient
    public Resource<JsonElement> getContentPage(String contentId, String reservationId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Uri.Builder builderBuildUpon = Uri.parse(this.environment.getBaseDCLMReservationServiceV2Url()).buildUpon();
        String baseContentPageUrl = this.environment.getBaseContentPageUrl();
        Intrinsics.checkNotNullExpressionValue(baseContentPageUrl, "getBaseContentPageUrl(...)");
        String string = builderBuildUpon.appendEncodedPath(StringsKt.replace$default(baseContentPageUrl, "{reservationId}", reservationId, false, 4, (Object) null)).appendQueryParameter(AtHomeContentPageFragment.ARG_CONTENT_ID, contentId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        try {
            return new Resource.Success((JsonElement) DclApiClientHelper.get$default(this.dclApiClientHelper, string, JsonElement.class, false, 4, null).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).acceptsJson().setJsonContentType().execute().getPayload());
        } catch (Exception e) {
            RequestMetricsAnalytics requestMetricsAnalytics = this.requestMetricsAnalytics;
            Intrinsics.checkNotNull(conversationId);
            Intrinsics.checkNotNull(correlationId);
            RequestMetricsAnalytics.recordFailCall$default(requestMetricsAnalytics, conversationId, correlationId, string, NetworkExtensionsKt.getHttpClientErrorCode(e), e.getLocalizedMessage(), null, 32, null);
            return new Resource.Error(null, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.remote.AtHomeApiClientImpl$getMagicBandGuidePage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeApiClientImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.remote.AtHomeApiClientImpl$getMagicBandGuidePage$2", f = "AtHomeApiClientImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resource<? extends JsonElement>>, Object> {
        int label;

        C05042(Continuation<? super C05042> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeApiClientImpl.this.new C05042(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Resource<? extends JsonElement>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Uri.Builder builderBuildUpon = Uri.parse(AtHomeApiClientImpl.this.environment.getBaseDCLMReservationServiceV2Url()).buildUpon();
                String magicBandGuideUrl = AtHomeApiClientImpl.this.environment.getMagicBandGuideUrl();
                Intrinsics.checkNotNullExpressionValue(magicBandGuideUrl, "getMagicBandGuideUrl(...)");
                String string = builderBuildUpon.appendEncodedPath(StringsKt.substringAfter$default(magicBandGuideUrl, "/", (String) null, 2, (Object) null)).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String conversationId = AtHomeApiClientImpl.this.apiHeaderProvider.getConversationId();
                String correlationId = AtHomeApiClientImpl.this.apiHeaderProvider.getCorrelationId();
                try {
                    return new Resource.Success((JsonElement) DclApiClientHelper.get$default(AtHomeApiClientImpl.this.dclApiClientHelper, string, JsonElement.class, false, 4, null).withHeader("x-app-version", AtHomeApiClientImpl.this.parkAppConfiguration.getAppVersionName()).acceptsJson().setJsonContentType().execute().getPayload());
                } catch (Exception e) {
                    RequestMetricsAnalytics requestMetricsAnalytics = AtHomeApiClientImpl.this.requestMetricsAnalytics;
                    Intrinsics.checkNotNull(conversationId);
                    Intrinsics.checkNotNull(correlationId);
                    RequestMetricsAnalytics.recordFailCall$default(requestMetricsAnalytics, conversationId, correlationId, string, NetworkExtensionsKt.getHttpClientErrorCode(e), e.getLocalizedMessage(), null, 32, null);
                    return new Resource.Error(null, 1, null);
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.go.disney.disneycruise.athome.remote.AtHomeApiClient
    public Object getMagicBandGuidePage(Continuation<? super Resource<? extends JsonElement>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C05042(null), continuation);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.remote.AtHomeApiClientImpl$downloadFolioGjePdf$2, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeApiClientImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/data/model/Resource;", "Ljava/io/InputStream;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.remote.AtHomeApiClientImpl$downloadFolioGjePdf$2", f = "AtHomeApiClientImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resource<? extends InputStream>>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $endpoint;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$endpoint = str;
            this.$confirmationNumber = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeApiClientImpl.this.new AnonymousClass2(this.$endpoint, this.$confirmationNumber, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Resource<? extends InputStream>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String strReplace$default = StringsKt.replace$default(AtHomeApiClientImpl.this.environment.getBaseDCLMReservationServiceV2Url() + "/" + StringsKt.substringAfter$default(this.$endpoint, "/", (String) null, 2, (Object) null), WebConstants.CONFIRMATION_NUMBER_PATH_PLACEHOLDER, this.$confirmationNumber, false, 4, (Object) null);
                String conversationId = AtHomeApiClientImpl.this.apiHeaderProvider.getConversationId();
                String correlationId = AtHomeApiClientImpl.this.apiHeaderProvider.getCorrelationId();
                try {
                    str = strReplace$default;
                    try {
                        return new Resource.Success(new ByteArrayInputStream((byte[]) DclApiClientHelper.get$default(AtHomeApiClientImpl.this.dclApiClientHelper, str, byte[].class, false, 4, null).withHeader(WebConstants.SWID_KEY, AtHomeApiClientImpl.this.environment.getSwidId()).acceptsAll().withResponseDecoder(new FileServiceDecoder()).addAllMediaContentTypeHeader().execute().getPayload()));
                    } catch (Exception e) {
                        e = e;
                        RequestMetricsAnalytics requestMetricsAnalytics = AtHomeApiClientImpl.this.requestMetricsAnalytics;
                        Intrinsics.checkNotNull(conversationId);
                        Intrinsics.checkNotNull(correlationId);
                        RequestMetricsAnalytics.recordFailCall$default(requestMetricsAnalytics, conversationId, correlationId, str, NetworkExtensionsKt.getHttpClientErrorCode(e), e.getLocalizedMessage(), null, 32, null);
                        return new Resource.Error(NetworkExtensionsKt.getHttpClientErrorCode(e));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = strReplace$default;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.go.disney.disneycruise.athome.remote.AtHomeApiClient
    public Object downloadFolioGjePdf(String str, String str2, Continuation<? super Resource<? extends InputStream>> continuation) {
        return BuildersKt.withContext(this.dispatcher, new AnonymousClass2(str, str2, null), continuation);
    }
}
