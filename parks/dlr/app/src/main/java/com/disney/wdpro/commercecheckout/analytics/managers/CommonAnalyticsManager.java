package com.disney.wdpro.commercecheckout.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CommonAnalyticsManager {
    private AnalyticsConfiguration analyticsConfiguration;
    private k analyticsHelper;
    private o crashHelper;

    public CommonAnalyticsManager(k kVar, AnalyticsConfiguration analyticsConfiguration, o oVar) {
        this.analyticsHelper = kVar;
        this.analyticsConfiguration = analyticsConfiguration;
        this.crashHelper = oVar;
    }

    private Map<String, Object> buildNewRelicMap(Map.Entry<String, Object>[] entryArr, String str) {
        HashMap mapT = q1.t();
        if (!y.b(str)) {
            mapT.put("action", str);
            mapT.put("eventName", "TrackAction");
        }
        for (Map.Entry<String, Object> entry : entryArr) {
            mapT.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapT;
    }

    private void trackAction(String str, String str2) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, str2);
        this.analyticsHelper.b(str, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), str));
        }
    }

    public void trackBackPressAction(String str) {
        trackAction(TrackActions.BACK_ACTION, str);
    }

    public void trackDismissAction(String str) {
        trackAction(TrackActions.DISMISS_ACTION, str);
    }

    public void trackSalesChatClickAction(i iVar) {
        this.analyticsHelper.b(TrackActions.SALES_CHAT_START_ACTION, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), TrackActions.SALES_CHAT_START_ACTION));
        }
    }
}
