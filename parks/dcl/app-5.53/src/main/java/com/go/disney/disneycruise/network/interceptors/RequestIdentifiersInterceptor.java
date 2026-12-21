package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseUtilsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: RequestIdentifiersInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/RequestIdentifiersInterceptor;", "Lokhttp3/Interceptor;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "requestMetricsAnalytics", "Lcom/go/disney/disneycruise/analytics/RequestMetricsAnalytics;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "<init>", "(Lcom/go/disney/disneycruise/util/ApiHeaderProvider;Lcom/go/disney/disneycruise/analytics/RequestMetricsAnalytics;Lcom/go/disney/disneycruise/settings/GtmConfig;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "trackFailedCall", "", "response", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class RequestIdentifiersInterceptor implements Interceptor {
    private final ApiHeaderProvider apiHeaderProvider;
    private final GtmConfig gtmConfig;
    private final RequestMetricsAnalytics requestMetricsAnalytics;

    @Inject
    public RequestIdentifiersInterceptor(ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, GtmConfig gtmConfig) {
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(requestMetricsAnalytics, "requestMetricsAnalytics");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        this.apiHeaderProvider = apiHeaderProvider;
        this.requestMetricsAnalytics = requestMetricsAnalytics;
        this.gtmConfig = gtmConfig;
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String conversationId = this.apiHeaderProvider.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        builderNewBuilder.header(WebConstants.CONVERSATION_ID_KEY, conversationId);
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        Intrinsics.checkNotNullExpressionValue(correlationId, "getCorrelationId(...)");
        builderNewBuilder.header(WebConstants.CORRELATION_ID_KEY, correlationId);
        Response responseProceed = chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
        if (ResponseUtilsKt.isUnsuccessful(responseProceed)) {
            trackFailedCall(responseProceed);
        }
        return responseProceed;
    }

    private final void trackFailedCall(Response response) {
        String endpointPathRegisterDeviceIP = this.gtmConfig.getEndpointPathRegisterDeviceIP();
        String requestBody = (endpointPathRegisterDeviceIP == null || !StringsKt.contains$default(response.request().url().toString(), endpointPathRegisterDeviceIP, false, 2, (Object) null)) ? null : ResponseUtilsKt.getRequestBody(response);
        RequestMetricsAnalytics requestMetricsAnalytics = this.requestMetricsAnalytics;
        String str = response.request().headers().get(WebConstants.CONVERSATION_ID_KEY);
        String str2 = str == null ? "" : str;
        String str3 = response.request().headers().get(WebConstants.CORRELATION_ID_KEY);
        requestMetricsAnalytics.recordFailCall(str2, str3 == null ? "" : str3, StringsKt.substringBefore$default(response.request().url().toString(), '?', (String) null, 2, (Object) null), String.valueOf(response.code()), response.message(), requestBody);
    }
}
