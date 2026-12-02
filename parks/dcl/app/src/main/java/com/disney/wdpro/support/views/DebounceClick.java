package com.disney.wdpro.support.views;

import android.os.SystemClock;
import android.view.View;
import com.disney.wdpro.support.util.AccessibilityUtil;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
