package com.disney.wdpro.support.views;

import android.os.SystemClock;
import android.view.View;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class m {
    private Map<View, Long> lastClickMap = new WeakHashMap();
    private long minimumInterval;

    public m(long j) {
        this.minimumInterval = j;
    }

    public boolean a(View view) {
        v80.b bVarK = v80.b.k(view.getContext());
        Long l = this.lastClickMap.get(view);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (l == null) {
            this.lastClickMap.put(view, Long.valueOf(jUptimeMillis));
            return true;
        }
        if (jUptimeMillis - l.longValue() <= this.minimumInterval && !bVarK.o()) {
            return false;
        }
        this.lastClickMap.put(view, Long.valueOf(jUptimeMillis));
        return true;
    }
}
