package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDataForChangePartyAnalyticsFactory_Factory implements e<OrionDataForChangePartyAnalyticsFactory> {

    private static final class InstanceHolder {
        static final OrionDataForChangePartyAnalyticsFactory_Factory INSTANCE = new OrionDataForChangePartyAnalyticsFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDataForChangePartyAnalyticsFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDataForChangePartyAnalyticsFactory newInstance() {
        return new OrionDataForChangePartyAnalyticsFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDataForChangePartyAnalyticsFactory m619get() {
        return newInstance();
    }
}
