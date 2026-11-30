package com.disney.wdpro.opp.dine.dashboard;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderDashboardAnalyticsProvider_Factory implements e<MobileOrderDashboardAnalyticsProvider> {

    private static final class InstanceHolder {
        static final MobileOrderDashboardAnalyticsProvider_Factory INSTANCE = new MobileOrderDashboardAnalyticsProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static MobileOrderDashboardAnalyticsProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MobileOrderDashboardAnalyticsProvider newInstance() {
        return new MobileOrderDashboardAnalyticsProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDashboardAnalyticsProvider m1004get() {
        return newInstance();
    }
}
