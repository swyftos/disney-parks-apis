package com.disney.wdpro.commercecheckout.analytics;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AnalyticsManagerFactory_Factory implements tk0.e<AnalyticsManagerFactory> {

    private static final class InstanceHolder {
        static final AnalyticsManagerFactory_Factory INSTANCE = new AnalyticsManagerFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static AnalyticsManagerFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnalyticsManagerFactory newInstance() {
        return new AnalyticsManagerFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsManagerFactory m0get() {
        return newInstance();
    }
}
