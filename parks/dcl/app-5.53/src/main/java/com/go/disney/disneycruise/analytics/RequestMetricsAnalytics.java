package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestMetricsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/analytics/RequestMetricsAnalytics;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "recordFailCall", "", "conversationId", "", "correlationId", "url", com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE, "errorMessage", "body", "valueOrNa", "value", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RequestMetricsAnalytics {
    private final AppMetricsHelper appMetricsHelper;

    @JvmOverloads
    public final void recordFailCall(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "conversationId");
        Intrinsics.checkNotNullParameter(str2, "correlationId");
        Intrinsics.checkNotNullParameter(str3, "url");
        Intrinsics.checkNotNullParameter(str4, com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE);
        recordFailCall$default(this, str, str2, str3, str4, str5, null, 32, null);
    }

    @Inject
    public RequestMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public static /* synthetic */ void recordFailCall$default(RequestMetricsAnalytics requestMetricsAnalytics, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        requestMetricsAnalytics.recordFailCall(str, str2, str3, str4, str5, str6);
    }

    @JvmOverloads
    public final void recordFailCall(String conversationId, String correlationId, String url, String errorCode, String errorMessage, String body) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorCode, com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE);
        HashMap map = new HashMap();
        map.put(WebConstants.CONVERSATION_ID_KEY, valueOrNa(conversationId));
        map.put(WebConstants.CORRELATION_ID_KEY, valueOrNa(correlationId));
        map.put("url", valueOrNa(url));
        map.put(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE, valueOrNa(errorCode));
        if (errorMessage == null) {
            errorMessage = "";
        }
        map.put("errorDescription", valueOrNa(errorMessage));
        if (body != null) {
            map.put("Body", valueOrNa(body));
        }
        this.appMetricsHelper.recordCustomEvent("requestIdentifier", "", map);
    }

    private final String valueOrNa(String value) {
        return value.length() == 0 ? "N/A" : value;
    }
}
