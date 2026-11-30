package com.disney.wdpro.mmdp.common.analytics.affiliations;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAnalyticsAffiliationsMapper_Factory implements e<MmdpAnalyticsAffiliationsMapper> {

    private static final class InstanceHolder {
        static final MmdpAnalyticsAffiliationsMapper_Factory INSTANCE = new MmdpAnalyticsAffiliationsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpAnalyticsAffiliationsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpAnalyticsAffiliationsMapper newInstance() {
        return new MmdpAnalyticsAffiliationsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAnalyticsAffiliationsMapper m55get() {
        return newInstance();
    }
}
