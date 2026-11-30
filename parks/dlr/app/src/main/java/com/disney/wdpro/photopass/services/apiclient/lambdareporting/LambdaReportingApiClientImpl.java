package com.disney.wdpro.photopass.services.apiclient.lambdareporting;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassLambdaReportingURLProvider;
import com.disney.wdpro.photopass.services.model.lambdareporting.AnalyticsResponse;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassLambdaReportingURLProvider;", "urlProvider", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassLambdaReportingURLProvider;Lcom/google/gson/Gson;)V", "", "statusCode", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "analyticsResponseFromStatusCode", "(I)Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "", "", "payload", "sendAnalytics", "(Ljava/util/List;)Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassLambdaReportingURLProvider;", "Lcom/google/gson/Gson;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@Instrumented
public final class LambdaReportingApiClientImpl implements LambdaReportingApiClient {

    @NotNull
    private final Gson gson;

    @NotNull
    private final y oauthApiClient;

    @NotNull
    private final PhotoPassLambdaReportingURLProvider urlProvider;

    @Inject
    public LambdaReportingApiClientImpl(@NotNull y yVar, @NotNull PhotoPassLambdaReportingURLProvider photoPassLambdaReportingURLProvider, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(yVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassLambdaReportingURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.oauthApiClient = yVar;
        this.urlProvider = photoPassLambdaReportingURLProvider;
        this.gson = gson;
    }

    private final AnalyticsResponse analyticsResponseFromStatusCode(int statusCode) {
        if (statusCode != 200) {
            return statusCode != 400 ? new AnalyticsResponse.ServiceError(null, Integer.valueOf(statusCode), 1, null) : AnalyticsResponse.BadRequest.INSTANCE;
        }
        return AnalyticsResponse.Success.INSTANCE;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClient
    @NotNull
    public AnalyticsResponse sendAnalytics(@NotNull List<String> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            Gson gson = this.gson;
            String string = payload.toString();
            return analyticsResponseFromStatusCode(y.a.d(this.oauthApiClient.d(this.urlProvider.photoPassLambdaReportingBaseServiceUrl(), JsonObject.class), (List) null, 1, (Object) null).d().m().f(PhotoPassConstants.MEDIA_REPORTING_SERVICE_PATH).p((JsonElement) (gson == null ? gson.fromJson(string, JsonElement.class) : GsonInstrumentation.fromJson(gson, string, JsonElement.class))).i().d());
        } catch (Exception e) {
            if (e instanceof JsonSyntaxException) {
                return AnalyticsResponse.BadRequest.INSTANCE;
            }
            return e instanceof j0 ? analyticsResponseFromStatusCode(e.getStatusCode()) : new AnalyticsResponse.ServiceError(e, null, 2, null);
        }
    }
}
