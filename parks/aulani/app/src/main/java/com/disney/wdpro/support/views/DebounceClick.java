package com.disney.wdpro.support.views;

import android.os.SystemClock;
import android.view.View;
import com.disney.wdpro.support.util.AccessibilityUtil;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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
        this.lastClickMap.put(clickedView, Long.valueOf(jUptimeMillis));
        return l == null || accessibilityUtil.isVoiceOverEnabled() || jUptimeMillis - l.longValue() > this.minimumInterval;
    }
}
