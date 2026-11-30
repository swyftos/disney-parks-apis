package com.disney.wdpro.ma.orion.ui.party.common;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultPartyCommonTextReplacementHelper_Factory implements e<OrionDefaultPartyCommonTextReplacementHelper> {

    private static final class InstanceHolder {
        static final OrionDefaultPartyCommonTextReplacementHelper_Factory INSTANCE = new OrionDefaultPartyCommonTextReplacementHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDefaultPartyCommonTextReplacementHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDefaultPartyCommonTextReplacementHelper newInstance() {
        return new OrionDefaultPartyCommonTextReplacementHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyCommonTextReplacementHelper m645get() {
        return newInstance();
    }
}
