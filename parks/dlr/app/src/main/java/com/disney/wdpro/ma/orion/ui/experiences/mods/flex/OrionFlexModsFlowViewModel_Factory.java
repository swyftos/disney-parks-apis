package com.disney.wdpro.ma.orion.ui.experiences.mods.flex;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsFlowViewModel_Factory implements e<OrionFlexModsFlowViewModel> {

    private static final class InstanceHolder {
        static final OrionFlexModsFlowViewModel_Factory INSTANCE = new OrionFlexModsFlowViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexModsFlowViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexModsFlowViewModel newInstance() {
        return new OrionFlexModsFlowViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsFlowViewModel m301get() {
        return newInstance();
    }
}
