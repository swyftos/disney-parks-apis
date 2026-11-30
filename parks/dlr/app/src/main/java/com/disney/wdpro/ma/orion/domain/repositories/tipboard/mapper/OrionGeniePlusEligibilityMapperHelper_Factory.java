package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusEligibilityMapperHelper_Factory implements e<OrionGeniePlusEligibilityMapperHelper> {

    private static final class InstanceHolder {
        static final OrionGeniePlusEligibilityMapperHelper_Factory INSTANCE = new OrionGeniePlusEligibilityMapperHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGeniePlusEligibilityMapperHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGeniePlusEligibilityMapperHelper newInstance() {
        return new OrionGeniePlusEligibilityMapperHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusEligibilityMapperHelper m106get() {
        return newInstance();
    }
}
