package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
