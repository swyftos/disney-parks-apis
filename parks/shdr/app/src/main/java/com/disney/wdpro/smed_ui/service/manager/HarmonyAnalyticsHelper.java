package com.disney.wdpro.smed_ui.service.manager;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ\"\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007J*\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007J*\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bJ\"\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getDefaultMap", "", "", "trackPageView", "", "pageName", "trackCTAClick", "ctaName", "trackPopupView", "popupName", "trackPageViewForResult", "drawResult", "trackPageViewWithPartySize", "partyMap", "trackCTAClickWithPartySize", "getPartySizeMap", "ap_number", "tkt_number", "ttl_number", "track", "event", "map", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class HarmonyAnalyticsHelper {
    private final AnalyticsHelper analyticsHelper;

    @Inject
    public HarmonyAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    private final Map<String, String> getDefaultMap() {
        HashMap map = new HashMap();
        map.put("screen_type", HarmonyAnalyticsValue.SCREEN_TYPE);
        return map;
    }

    public final Map<String, String> getPartySizeMap(String ap_number, String tkt_number, String ttl_number) {
        Intrinsics.checkNotNullParameter(ap_number, "ap_number");
        Intrinsics.checkNotNullParameter(tkt_number, "tkt_number");
        Intrinsics.checkNotNullParameter(ttl_number, "ttl_number");
        HashMap map = new HashMap();
        map.put(HarmonyAnalyticsKey.PARTY_AP_NUMBER, ap_number);
        map.put(HarmonyAnalyticsKey.PARTY_TKT_NUMBER, tkt_number);
        map.put(HarmonyAnalyticsKey.PARTY_TTL_NUMBER, ttl_number);
        return map;
    }

    public final void track(String event, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        this.analyticsHelper.trackEvent(event, map);
    }

    public final void trackCTAClick(String pageName, String ctaName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        defaultMap.put("cta_name", ctaName);
        track("cta_click", defaultMap);
    }

    public final void trackCTAClickWithPartySize(String pageName, String ctaName, Map<String, String> partyMap) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        Intrinsics.checkNotNullParameter(partyMap, "partyMap");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        defaultMap.put("cta_name", ctaName);
        defaultMap.putAll(partyMap);
        track("cta_click", defaultMap);
    }

    public final void trackPageView(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        track("page_view", defaultMap);
    }

    public final void trackPageViewForResult(String pageName, String drawResult) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(drawResult, "drawResult");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        defaultMap.put(HarmonyAnalyticsKey.DRAW_RESULT, drawResult);
        track("page_view", defaultMap);
    }

    public final void trackPageViewWithPartySize(String pageName, Map<String, String> partyMap) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(partyMap, "partyMap");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        defaultMap.putAll(partyMap);
        track("page_view", defaultMap);
    }

    public final void trackPopupView(String pageName, String popupName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        Map<String, String> defaultMap = getDefaultMap();
        defaultMap.put("page_name", pageName);
        defaultMap.put("popup_name", popupName);
        track("popup_view", defaultMap);
    }
}
