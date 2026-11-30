package com.disney.wdpro.ma.orion.ui.party.common;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultMaxPartyLimiter_Factory implements e<OrionDefaultMaxPartyLimiter> {

    private static final class InstanceHolder {
        static final OrionDefaultMaxPartyLimiter_Factory INSTANCE = new OrionDefaultMaxPartyLimiter_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDefaultMaxPartyLimiter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDefaultMaxPartyLimiter newInstance() {
        return new OrionDefaultMaxPartyLimiter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultMaxPartyLimiter m643get() {
        return newInstance();
    }
}
