package com.disney.wdpro.glimmer.utils;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerAnalyticsUtils {
    public static final GlimmerAnalyticsUtils INSTANCE = new GlimmerAnalyticsUtils();

    private GlimmerAnalyticsUtils() {
    }

    public final Map createBindStatusView(boolean z) {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/binding");
        map.put("binding_status", z ? "binded" : "not_binded");
        return map;
    }

    public final Map createBindingLinkage() {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/binding/linkage");
        return map;
    }

    public final Map createNightSkyVideo() {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/night_sky/intro_vid");
        return map;
    }

    public final Map createShareDraw() {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/draw_result_share");
        return map;
    }

    public final Map createShareGenera() {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/share");
        return map;
    }

    public final Map createVideoEndMap() {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/intro/video");
        return map;
    }

    public final Map createVideoStartMap() {
        HashMap map = new HashMap();
        map.put("screen_type", "glimmer");
        map.put("page_name", "glimmer/intro");
        return map;
    }

    public final void trackWithCTAClick(AnalyticsHelper analyticsHelper, Map map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("cta_click", map);
    }

    public final void trackWithCocos(AnalyticsHelper analyticsHelper, String event, Map map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent(event, map);
    }

    public final void trackWithPageView(AnalyticsHelper analyticsHelper, Map map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("page_view", map);
    }

    public final void trackWithPopupClick(AnalyticsHelper analyticsHelper, Map map) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(map, "map");
        analyticsHelper.trackEvent("popup_click", map);
    }

    public final Map withCTAName(Map map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("cta_name", value);
        return map;
    }

    public final Map withPopUpName(Map map, String value) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(value, "value");
        map.put("popup_name", value);
        return map;
    }
}
