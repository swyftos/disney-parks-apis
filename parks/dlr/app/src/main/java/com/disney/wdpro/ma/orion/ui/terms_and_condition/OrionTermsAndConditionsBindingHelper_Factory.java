package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsBindingHelper_Factory implements e<OrionTermsAndConditionsBindingHelper> {

    private static final class InstanceHolder {
        static final OrionTermsAndConditionsBindingHelper_Factory INSTANCE = new OrionTermsAndConditionsBindingHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionTermsAndConditionsBindingHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionTermsAndConditionsBindingHelper newInstance() {
        return new OrionTermsAndConditionsBindingHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTermsAndConditionsBindingHelper m952get() {
        return newInstance();
    }
}
