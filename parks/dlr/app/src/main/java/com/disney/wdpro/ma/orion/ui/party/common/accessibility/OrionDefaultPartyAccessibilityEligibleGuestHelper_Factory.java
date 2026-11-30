package com.disney.wdpro.ma.orion.ui.party.common.accessibility;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultPartyAccessibilityEligibleGuestHelper_Factory implements e<OrionDefaultPartyAccessibilityEligibleGuestHelper> {

    private static final class InstanceHolder {
        static final OrionDefaultPartyAccessibilityEligibleGuestHelper_Factory INSTANCE = new OrionDefaultPartyAccessibilityEligibleGuestHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDefaultPartyAccessibilityEligibleGuestHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDefaultPartyAccessibilityEligibleGuestHelper newInstance() {
        return new OrionDefaultPartyAccessibilityEligibleGuestHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyAccessibilityEligibleGuestHelper m648get() {
        return newInstance();
    }
}
