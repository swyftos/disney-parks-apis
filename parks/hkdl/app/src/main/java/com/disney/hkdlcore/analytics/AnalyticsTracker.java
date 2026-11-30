package com.disney.hkdlcore.analytics;

import java.util.HashMap;
import java.util.Map;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class AnalyticsTracker {
    String TAG = AnalyticsTracker.class.getSimpleName();
    private final j analyticsHelper;

    public AnalyticsTracker(j jVar) {
        this.analyticsHelper = jVar;
    }

    public void trackAction(String str, String str2) {
        Map mapO = this.analyticsHelper.o();
        if (str != null) {
            mapO.put("link.category", str);
        }
        this.analyticsHelper.b(str2, mapO);
    }

    public void trackPage(String str) {
        this.analyticsHelper.d(str, getClass().getSimpleName(), this.analyticsHelper.o());
    }

    public void trackPage(String str, Map<String, String> map) {
        this.analyticsHelper.o().putAll(map);
        this.analyticsHelper.d(str, getClass().getSimpleName(), map);
    }

    public void trackAction(String str, String str2, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (str != null) {
            map2.put("link.category", str2);
        }
        map2.putAll(map);
        this.analyticsHelper.b(str2, map2);
    }
}
