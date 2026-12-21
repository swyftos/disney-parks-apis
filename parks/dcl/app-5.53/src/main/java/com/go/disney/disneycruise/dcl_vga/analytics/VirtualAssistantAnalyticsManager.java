package com.go.disney.disneycruise.dcl_vga.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_vga.domain.VgaEvent;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAssistantAnalyticsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/analytics/VirtualAssistantAnalyticsManager;", "", "analyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackVirtualAssistantState", "", "trackDeeplinkOpening", "trackNewRelicEvent", "vgaEvent", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent;", "Companion", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualAssistantAnalyticsManager {
    private final DclOnBoardAnalyticsHelper analyticsHelper;
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public VirtualAssistantAnalyticsManager(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.analyticsHelper = dclOnBoardAnalyticsHelper;
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackVirtualAssistantState() {
        this.analyticsHelper.newAnalytics().addContextData("entity.type", AnalyticsConstants.VIRTUAL_ASSISTANT_ENTITY_TYPE).trackState(AnalyticsConstants.VIRTUAL_ASSISTANT_STATE);
    }

    public final void trackDeeplinkOpening() {
        this.analyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CHATBOT_REDIRECT_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.CHATBOT_REDIRECT_ACTION);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackNewRelicEvent(VgaEvent vgaEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vgaEvent, "vgaEvent");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("companyKey", vgaEvent.getCompanyKey());
        linkedHashMap.put("companyUrl", vgaEvent.getCompanyUrl());
        linkedHashMap.put("configJwtUrl", vgaEvent.getConfigJwtUrl());
        if (vgaEvent instanceof VgaEvent.DeeplinkClick) {
            linkedHashMap.put(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, ((VgaEvent.DeeplinkClick) vgaEvent).getDeeplink());
            linkedHashMap.put("payload", "no-data");
        } else if (vgaEvent instanceof VgaEvent.TokenRequest) {
            VgaEvent.TokenRequest tokenRequest = (VgaEvent.TokenRequest) vgaEvent;
            linkedHashMap.put("payload", tokenRequest.getPayload());
            linkedHashMap.put("statusCode", tokenRequest.getStatusCode());
            linkedHashMap.put("responseTime", tokenRequest.getResponseTime());
        } else {
            if (!(vgaEvent instanceof VgaEvent.VgaError)) {
                throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put("errorName", ((VgaEvent.VgaError) vgaEvent).getErrorName());
            linkedHashMap.put("payload", "no-data");
        }
        this.appMetricsHelper.recordCustomEvent("VgaEvents", vgaEvent.getVgaEventName(), linkedHashMap);
    }
}
