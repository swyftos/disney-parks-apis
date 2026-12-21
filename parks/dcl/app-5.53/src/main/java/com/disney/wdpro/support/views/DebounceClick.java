package com.disney.wdpro.support.views;

import android.os.SystemClock;
import android.view.View;
import com.disney.wdpro.support.util.AccessibilityUtil;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DebounceClick {
    private Map<View, Long> lastClickMap = new WeakHashMap();
    private long minimumInterval;

    public DebounceClick(long minimumInterval) {
        this.minimumInterval = minimumInterval;
    }

    public boolean debounceClick(View clickedView) {
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(clickedView.getContext());
        Long l = this.lastClickMap.get(clickedView);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (l == null) {
            this.lastClickMap.put(clickedView, Long.valueOf(jUptimeMillis));
            return true;
        }
        if (jUptimeMillis - l.longValue() <= this.minimumInterval && !accessibilityUtil.isVoiceOverEnabled()) {
            return false;
        }
        this.lastClickMap.put(clickedView, Long.valueOf(jUptimeMillis));
        return true;
    }
}
