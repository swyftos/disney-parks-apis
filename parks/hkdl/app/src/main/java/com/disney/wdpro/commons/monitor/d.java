package com.disney.wdpro.commons.monitor;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class d {
    private final qm.j analyticsHelper;
    private AtomicBoolean analyticsSent = new AtomicBoolean(false);
    private long start;

    @Inject
    public d(qm.j jVar) {
        this.analyticsHelper = jVar;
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
        Map<String, String> mapO = this.analyticsHelper.o();
        mapO.put("app.loadtime", str);
        this.analyticsHelper.b("App Load Time", mapO);
    }
}
