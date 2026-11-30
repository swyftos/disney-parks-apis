package com.disney.wdpro.ma.orion.ui.party.common.analytics;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyEVarBuilderImpl_Factory implements e<OrionPartyEVarBuilderImpl> {

    private static final class InstanceHolder {
        static final OrionPartyEVarBuilderImpl_Factory INSTANCE = new OrionPartyEVarBuilderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPartyEVarBuilderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPartyEVarBuilderImpl newInstance() {
        return new OrionPartyEVarBuilderImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyEVarBuilderImpl m655get() {
        return newInstance();
    }
}
