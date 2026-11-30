package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class AnalyticsTimeTracker {
    private final AnalyticsHelper analyticsHelper;
    private AtomicBoolean analyticsSent = new AtomicBoolean(false);
    private long start;

    @Inject
    public AnalyticsTimeTracker(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    private long getTime() {
        return System.currentTimeMillis() - this.start;
    }

    public void startTracking() {
        this.start = System.currentTimeMillis();
    }

    public void trackTime() {
        if (this.analyticsSent.getAndSet(true)) {
            return;
        }
        String str = String.format("%.3f", Float.valueOf(getTime() / 1000.0f));
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("app.loadtime", str);
        this.analyticsHelper.trackAction("App Load Time", defaultContext);
    }
}
