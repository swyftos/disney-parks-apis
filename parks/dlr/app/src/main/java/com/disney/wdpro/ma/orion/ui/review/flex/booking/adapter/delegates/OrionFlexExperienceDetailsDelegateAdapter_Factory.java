package com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexExperienceDetailsDelegateAdapter_Factory implements e<OrionFlexExperienceDetailsDelegateAdapter> {

    private static final class InstanceHolder {
        static final OrionFlexExperienceDetailsDelegateAdapter_Factory INSTANCE = new OrionFlexExperienceDetailsDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexExperienceDetailsDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexExperienceDetailsDelegateAdapter newInstance() {
        return new OrionFlexExperienceDetailsDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexExperienceDetailsDelegateAdapter m829get() {
        return newInstance();
    }
}
