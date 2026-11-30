package com.disney.wdpro.ma.orion.ui.party.common;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultPartyAccessibilityGenieGuestHelper_Factory implements e<OrionDefaultPartyAccessibilityGenieGuestHelper> {

    private static final class InstanceHolder {
        static final OrionDefaultPartyAccessibilityGenieGuestHelper_Factory INSTANCE = new OrionDefaultPartyAccessibilityGenieGuestHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDefaultPartyAccessibilityGenieGuestHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDefaultPartyAccessibilityGenieGuestHelper newInstance() {
        return new OrionDefaultPartyAccessibilityGenieGuestHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyAccessibilityGenieGuestHelper m644get() {
        return newInstance();
    }
}
