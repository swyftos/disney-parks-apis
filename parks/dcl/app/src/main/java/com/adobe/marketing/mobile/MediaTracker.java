package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface MediaTracker {
    void trackComplete();

    void trackError(String str);

    void trackEvent(Media.Event event, Map<String, Object> map, Map<String, String> map2);

    void trackPause();

    void trackPlay();

    void trackSessionEnd();

    void trackSessionStart(Map<String, Object> map, Map<String, String> map2);

    void updateCurrentPlayhead(double d);

    void updateQoEObject(Map<String, Object> map);
}
