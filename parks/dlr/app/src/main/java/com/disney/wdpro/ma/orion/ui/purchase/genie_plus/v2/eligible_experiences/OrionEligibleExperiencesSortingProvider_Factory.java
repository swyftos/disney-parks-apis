package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionEligibleExperiencesSortingProvider_Factory implements e<OrionEligibleExperiencesSortingProvider> {

    private static final class InstanceHolder {
        static final OrionEligibleExperiencesSortingProvider_Factory INSTANCE = new OrionEligibleExperiencesSortingProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionEligibleExperiencesSortingProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionEligibleExperiencesSortingProvider newInstance() {
        return new OrionEligibleExperiencesSortingProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesSortingProvider m754get() {
        return newInstance();
    }
}
