package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsPartyCommonTextReplacementHelper_Factory implements e<OrionFlexModsPartyCommonTextReplacementHelper> {

    private static final class InstanceHolder {
        static final OrionFlexModsPartyCommonTextReplacementHelper_Factory INSTANCE = new OrionFlexModsPartyCommonTextReplacementHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexModsPartyCommonTextReplacementHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexModsPartyCommonTextReplacementHelper newInstance() {
        return new OrionFlexModsPartyCommonTextReplacementHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsPartyCommonTextReplacementHelper m332get() {
        return newInstance();
    }
}
