package com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCancelPartyScreenContentMapper_Factory implements e<OrionCancelPartyScreenContentMapper> {

    private static final class InstanceHolder {
        static final OrionCancelPartyScreenContentMapper_Factory INSTANCE = new OrionCancelPartyScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionCancelPartyScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionCancelPartyScreenContentMapper newInstance() {
        return new OrionCancelPartyScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyScreenContentMapper m212get() {
        return newInstance();
    }
}
