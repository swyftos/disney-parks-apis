package com.disney.wdpro.my_plans_ui.presentation.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansAnalyticsManager_Factory implements e<MyPlansAnalyticsManager> {
    private final j<k> analyticsHelperProvider;
    private final j<MyPlansAnalytics> myPlansAnalyticsProvider;

    private MyPlansAnalyticsManager_Factory(j<k> jVar, j<MyPlansAnalytics> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.myPlansAnalyticsProvider = jVar2;
    }

    public static MyPlansAnalyticsManager_Factory create(j<k> jVar, j<MyPlansAnalytics> jVar2) {
        return new MyPlansAnalyticsManager_Factory(jVar, jVar2);
    }

    public static MyPlansAnalyticsManager newInstance(k kVar, MyPlansAnalytics myPlansAnalytics) {
        return new MyPlansAnalyticsManager(kVar, myPlansAnalytics);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansAnalyticsManager m269get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (MyPlansAnalytics) this.myPlansAnalyticsProvider.get());
    }
}
