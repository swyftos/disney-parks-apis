package com.disney.wdpro.support.views;

import android.os.SystemClock;
import android.view.View;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class m {
    private Map<View, Long> lastClickMap = new WeakHashMap();
    private long minimumInterval;

    public m(long j) {
        this.minimumInterval = j;
    }

    public boolean a(View view) {
        com.disney.wdpro.facility.flex.b bVarR = com.disney.wdpro.facility.flex.b.r(view.getContext());
        Long l = this.lastClickMap.get(view);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (l == null) {
            this.lastClickMap.put(view, Long.valueOf(jUptimeMillis));
            return true;
        }
        if (jUptimeMillis - l.longValue() <= this.minimumInterval && !bVarR.w()) {
            return false;
        }
        this.lastClickMap.put(view, Long.valueOf(jUptimeMillis));
        return true;
    }
}
