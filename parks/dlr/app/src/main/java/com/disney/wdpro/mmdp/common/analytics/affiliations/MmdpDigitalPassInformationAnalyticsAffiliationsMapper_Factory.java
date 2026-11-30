package com.disney.wdpro.mmdp.common.analytics.affiliations;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDigitalPassInformationAnalyticsAffiliationsMapper_Factory implements e<MmdpDigitalPassInformationAnalyticsAffiliationsMapper> {

    private static final class InstanceHolder {
        static final MmdpDigitalPassInformationAnalyticsAffiliationsMapper_Factory INSTANCE = new MmdpDigitalPassInformationAnalyticsAffiliationsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpDigitalPassInformationAnalyticsAffiliationsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpDigitalPassInformationAnalyticsAffiliationsMapper newInstance() {
        return new MmdpDigitalPassInformationAnalyticsAffiliationsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDigitalPassInformationAnalyticsAffiliationsMapper m56get() {
        return newInstance();
    }
}
