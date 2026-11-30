package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAFacilityToOrionFlexModsFacilityInfo_Factory implements e<MAFacilityToOrionFlexModsFacilityInfo> {

    private static final class InstanceHolder {
        static final MAFacilityToOrionFlexModsFacilityInfo_Factory INSTANCE = new MAFacilityToOrionFlexModsFacilityInfo_Factory();

        private InstanceHolder() {
        }
    }

    public static MAFacilityToOrionFlexModsFacilityInfo_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAFacilityToOrionFlexModsFacilityInfo newInstance() {
        return new MAFacilityToOrionFlexModsFacilityInfo();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityToOrionFlexModsFacilityInfo m393get() {
        return newInstance();
    }
}
