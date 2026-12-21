package com.go.disney.disneycruise.athome.ewcs;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EwcsIntegrationAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationAnalytics;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "errorClassifier", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenErrorClassifier;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenErrorClassifier;)V", "recordFetchConsentTokenFailure", "", "result", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "trigger", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;", "resolveGraphqlEndpoint", "", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class EwcsIntegrationAnalytics {
    private static final int MAX_REASON_LENGTH = 500;
    private static final String RELEASE_BUILD_TYPE = "release";
    private final AppMetricsHelper appMetricsHelper;
    private final ConsentTokenErrorClassifier errorClassifier;
    private final ParkAppConfiguration parkAppConfiguration;
    public static final int $stable = 8;

    @Inject
    public EwcsIntegrationAnalytics(AppMetricsHelper appMetricsHelper, ParkAppConfiguration parkAppConfiguration, ConsentTokenErrorClassifier consentTokenErrorClassifier) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(consentTokenErrorClassifier, "errorClassifier");
        this.appMetricsHelper = appMetricsHelper;
        this.parkAppConfiguration = parkAppConfiguration;
        this.errorClassifier = consentTokenErrorClassifier;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void recordFetchConsentTokenFailure(ConsentTokenResult result, EwcsFetchTrigger trigger) throws NoWhenBranchMatchedException {
        String simpleName;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        boolean z = result instanceof ConsentTokenResult.HttpError;
        int statusCode = z ? ((ConsentTokenResult.HttpError) result).getStatusCode() : -1;
        if (result instanceof ConsentTokenResult.InvalidResponseError) {
            simpleName = ((ConsentTokenResult.InvalidResponseError) result).getReason();
        } else if (z) {
            ConsentTokenResult.HttpError httpError = (ConsentTokenResult.HttpError) result;
            String message = httpError.getMessage();
            if (message == null) {
                simpleName = "HTTP " + httpError.getStatusCode();
            } else {
                simpleName = message;
            }
        } else if (result instanceof ConsentTokenResult.NetworkError) {
            simpleName = ((ConsentTokenResult.NetworkError) result).getCause().getClass().getSimpleName();
        } else {
            if (!(result instanceof ConsentTokenResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            simpleName = "";
        }
        Pair pair = TuplesKt.to("operation", EWCSService.OPERATION_NAME);
        Pair pair2 = TuplesKt.to("category", this.errorClassifier.analyticsCategory(result));
        Pair pair3 = TuplesKt.to("httpStatus", Integer.valueOf(statusCode));
        Pair pair4 = TuplesKt.to("trigger", trigger.name());
        Pair pair5 = TuplesKt.to("retryable", Boolean.valueOf(this.errorClassifier.isRetryable(result)));
        Intrinsics.checkNotNull(simpleName);
        this.appMetricsHelper.recordCustomEvent("MobileRequestError", "EWCSFetchConsentTokenError", MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to(AnalyticsConstants.REASON_EVENT_ATTRIBUTE, StringsKt.take(simpleName, MAX_REASON_LENGTH)), TuplesKt.to("url", resolveGraphqlEndpoint())}));
    }

    private final String resolveGraphqlEndpoint() {
        return Intrinsics.areEqual("release", this.parkAppConfiguration.getAppBuildInfo()) ? EWCSService.PROD_ENDPOINT : EWCSService.QA_ENDPOINT;
    }
}
