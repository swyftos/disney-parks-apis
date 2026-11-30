package com.disney.wdpro.commercecheckout.analytics.managers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ImportantDetailsAnalyticsManager {
    private final AnalyticsConfiguration analyticsConfiguration;
    private final k analyticsHelper;
    private final String callingPageName;
    private final o crashHelper;
    private final String pageStem;

    public ImportantDetailsAnalyticsManager(k kVar, String str, String str2, o oVar, AnalyticsConfiguration analyticsConfiguration) {
        this.analyticsHelper = kVar;
        this.pageStem = str;
        this.callingPageName = str2;
        this.crashHelper = oVar;
        this.analyticsConfiguration = analyticsConfiguration;
    }

    private Map<String, Object> buildNewRelicMap(Map.Entry<String, Object> entry, String str, String str2) {
        HashMap mapT = q1.t();
        if (!y.b(str)) {
            mapT.put("callingPageName", str);
        }
        if (!y.b(str2)) {
            mapT.put("state", str2);
            mapT.put("eventName", "TrackState");
        }
        mapT.put(entry.getKey(), String.valueOf(entry.getValue()));
        return mapT;
    }

    public void trackState() {
        this.analyticsHelper.i(this.pageStem, this.callingPageName, new Map.Entry[]{AnalyticsContextData.LINK_STORE_CONSUMER});
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(new AbstractMap.SimpleImmutableEntry(AnalyticsContextData.STORE, AnalyticsContextData.CONSUMER), this.callingPageName, this.pageStem));
        }
    }
}
