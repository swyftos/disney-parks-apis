package com.disney.wdpro.ma.orion.ui.party.common;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultPartyNotEligibleGuestTextReplacementHelper_Factory implements e<OrionDefaultPartyNotEligibleGuestTextReplacementHelper> {

    private static final class InstanceHolder {
        static final OrionDefaultPartyNotEligibleGuestTextReplacementHelper_Factory INSTANCE = new OrionDefaultPartyNotEligibleGuestTextReplacementHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDefaultPartyNotEligibleGuestTextReplacementHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDefaultPartyNotEligibleGuestTextReplacementHelper newInstance() {
        return new OrionDefaultPartyNotEligibleGuestTextReplacementHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyNotEligibleGuestTextReplacementHelper m646get() {
        return newInstance();
    }
}
