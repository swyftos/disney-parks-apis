package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class AnalyticsTimeTracker {
    private final AnalyticsHelper analyticsHelper;
    private AtomicBoolean analyticsSent = new AtomicBoolean(false);
    private long start;

    @Inject
    public AnalyticsTimeTracker(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    public void startTracking() {
        this.start = System.currentTimeMillis();
    }

    public void trackTime() {
        if (this.analyticsSent.getAndSet(true)) {
            return;
        }
        String str = String.format("%.3f", Float.valueOf(getTime() / 1000.0f));
        Map<String, String> defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("app.loadtime", str);
        this.analyticsHelper.trackAction("App Load Time", defaultContext);
    }

    private long getTime() {
        return System.currentTimeMillis() - this.start;
    }
}
