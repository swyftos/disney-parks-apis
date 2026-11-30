package com.disney.wdpro.support.views;

import android.os.SystemClock;
import android.view.View;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DebounceClick {
    private Map<View, Long> lastClickMap = new WeakHashMap();
    private long minimumInterval;

    public DebounceClick(long j) {
        this.minimumInterval = j;
    }

    public boolean debounceClick(View view) {
        Long l = this.lastClickMap.get(view);
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.lastClickMap.put(view, Long.valueOf(jUptimeMillis));
        return l == null || jUptimeMillis - l.longValue() > this.minimumInterval;
    }
}
