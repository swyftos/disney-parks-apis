package com.disney.wdpro.commons.monitor;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class d {
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private AtomicBoolean analyticsSent = new AtomicBoolean(false);
    private long start;

    @Inject
    public d(com.disney.wdpro.analytics.k kVar) {
        this.analyticsHelper = kVar;
    }

    private long a() {
        return System.currentTimeMillis() - this.start;
    }

    public void b() {
        this.start = System.currentTimeMillis();
    }

    public void c() {
        if (this.analyticsSent.getAndSet(true)) {
            return;
        }
        String str = String.format("%.3f", Float.valueOf(a() / 1000.0f));
        Map mapR = this.analyticsHelper.r();
        mapR.put("app.loadtime", str);
        this.analyticsHelper.b("App Load Time", mapR);
    }
}
