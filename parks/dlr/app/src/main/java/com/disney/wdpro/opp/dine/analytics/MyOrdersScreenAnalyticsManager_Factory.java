package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import mp.w;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MyOrdersScreenAnalyticsManager_Factory implements e<MyOrdersScreenAnalyticsManager> {
    private final j<w> myOrdersScreenAnalyticsProvider;
    private final j<OppTimeFormatter> timeFormatterProvider;

    private MyOrdersScreenAnalyticsManager_Factory(j<w> jVar, j<OppTimeFormatter> jVar2) {
        this.myOrdersScreenAnalyticsProvider = jVar;
        this.timeFormatterProvider = jVar2;
    }

    public static MyOrdersScreenAnalyticsManager_Factory create(j<w> jVar, j<OppTimeFormatter> jVar2) {
        return new MyOrdersScreenAnalyticsManager_Factory(jVar, jVar2);
    }

    public static MyOrdersScreenAnalyticsManager newInstance(w wVar, OppTimeFormatter oppTimeFormatter) {
        return new MyOrdersScreenAnalyticsManager(wVar, oppTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyOrdersScreenAnalyticsManager m987get() {
        return newInstance((w) this.myOrdersScreenAnalyticsProvider.get(), (OppTimeFormatter) this.timeFormatterProvider.get());
    }
}
