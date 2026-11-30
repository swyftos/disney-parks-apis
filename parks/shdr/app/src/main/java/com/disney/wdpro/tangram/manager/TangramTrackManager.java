package com.disney.wdpro.tangram.manager;

import com.disney.wdpro.analytics.AnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ,\u0010\u000f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram/manager/TangramTrackManager;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "trackWithSecondFlowRefreshStatus", "", "screenType", "", "pageName", "moduleName", "todayFirst", "", TangramTrackConstants.VALUE_REFRESHED, "trackWithSecondFlowModuleClick", "track", "model", "Lcom/disney/wdpro/tangram/manager/TangramEventModel;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramTrackManager {
    private final AnalyticsHelper analyticsHelper;

    public TangramTrackManager(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    private final void track(TangramEventModel model) {
        this.analyticsHelper.trackEvent(model.getEventName(), model.getCombinedProperties());
    }

    public final void trackWithSecondFlowModuleClick(String screenType, String pageName, String moduleName, boolean todayFirst) {
        if (screenType == null) {
            screenType = "";
        }
        if (pageName == null) {
            pageName = "";
        }
        if (moduleName == null) {
            moduleName = "";
        }
        track(new TangramEventModel.SecondFlowModuleClickData(screenType, pageName, moduleName, todayFirst ? "yes" : "no"));
    }

    public final void trackWithSecondFlowRefreshStatus(String screenType, String pageName, String moduleName, boolean todayFirst, boolean refreshed) {
        if (screenType == null) {
            screenType = "";
        }
        track(new TangramEventModel.SecondFlowRefreshStatusData(screenType, pageName == null ? "" : pageName, moduleName == null ? "" : moduleName, todayFirst ? "yes" : "no", refreshed ? TangramTrackConstants.VALUE_REFRESHED : TangramTrackConstants.VALUE_NO_REFRESH));
    }
}
