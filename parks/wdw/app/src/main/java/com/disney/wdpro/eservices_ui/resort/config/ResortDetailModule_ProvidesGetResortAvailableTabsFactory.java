package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvidesGetResortAvailableTabsFactory implements e<GetResortAvailableTabs> {
    private final ResortDetailModule module;
    private final j<ResortFacilitiesUIManager> resortFacilitiesUIManagerProvider;

    private ResortDetailModule_ProvidesGetResortAvailableTabsFactory(ResortDetailModule resortDetailModule, j<ResortFacilitiesUIManager> jVar) {
        this.module = resortDetailModule;
        this.resortFacilitiesUIManagerProvider = jVar;
    }

    public static ResortDetailModule_ProvidesGetResortAvailableTabsFactory create(ResortDetailModule resortDetailModule, j<ResortFacilitiesUIManager> jVar) {
        return new ResortDetailModule_ProvidesGetResortAvailableTabsFactory(resortDetailModule, jVar);
    }

    public static GetResortAvailableTabs providesGetResortAvailableTabs(ResortDetailModule resortDetailModule, ResortFacilitiesUIManager resortFacilitiesUIManager) {
        return (GetResortAvailableTabs) i.e(resortDetailModule.providesGetResortAvailableTabs(resortFacilitiesUIManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetResortAvailableTabs m320get() {
        return providesGetResortAvailableTabs(this.module, (ResortFacilitiesUIManager) this.resortFacilitiesUIManagerProvider.get());
    }
}
