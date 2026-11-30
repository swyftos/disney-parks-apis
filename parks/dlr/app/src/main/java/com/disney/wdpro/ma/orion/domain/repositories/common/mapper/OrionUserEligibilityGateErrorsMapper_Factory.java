package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionUserEligibilityGateErrorsMapper_Factory implements e<OrionUserEligibilityGateErrorsMapper> {

    private static final class InstanceHolder {
        static final OrionUserEligibilityGateErrorsMapper_Factory INSTANCE = new OrionUserEligibilityGateErrorsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionUserEligibilityGateErrorsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionUserEligibilityGateErrorsMapper newInstance() {
        return new OrionUserEligibilityGateErrorsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUserEligibilityGateErrorsMapper m23get() {
        return newInstance();
    }
}
