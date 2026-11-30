package com.disney.wdpro.ma.orion.ui.genie;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOnboardingParkListImpl_Factory implements e<OrionOnboardingParkListImpl> {

    private static final class InstanceHolder {
        static final OrionOnboardingParkListImpl_Factory INSTANCE = new OrionOnboardingParkListImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionOnboardingParkListImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionOnboardingParkListImpl newInstance() {
        return new OrionOnboardingParkListImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOnboardingParkListImpl m415get() {
        return newInstance();
    }
}
