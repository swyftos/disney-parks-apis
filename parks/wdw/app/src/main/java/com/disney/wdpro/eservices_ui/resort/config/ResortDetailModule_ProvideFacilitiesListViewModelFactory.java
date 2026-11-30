package com.disney.wdpro.eservices_ui.resort.config;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideFacilitiesListViewModelFactory implements e<r1> {
    private final j<ResortAnalyticsUtils> analyticsUtilsProvider;
    private final ResortDetailModule module;
    private final j<ResortFacilitiesUIManager> resortFacilitiesUIManagerProvider;

    private ResortDetailModule_ProvideFacilitiesListViewModelFactory(ResortDetailModule resortDetailModule, j<ResortFacilitiesUIManager> jVar, j<ResortAnalyticsUtils> jVar2) {
        this.module = resortDetailModule;
        this.resortFacilitiesUIManagerProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
    }

    public static ResortDetailModule_ProvideFacilitiesListViewModelFactory create(ResortDetailModule resortDetailModule, j<ResortFacilitiesUIManager> jVar, j<ResortAnalyticsUtils> jVar2) {
        return new ResortDetailModule_ProvideFacilitiesListViewModelFactory(resortDetailModule, jVar, jVar2);
    }

    public static r1 provideFacilitiesListViewModel(ResortDetailModule resortDetailModule, ResortFacilitiesUIManager resortFacilitiesUIManager, ResortAnalyticsUtils resortAnalyticsUtils) {
        return (r1) i.e(resortDetailModule.provideFacilitiesListViewModel(resortFacilitiesUIManager, resortAnalyticsUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m291get() {
        return provideFacilitiesListViewModel(this.module, (ResortFacilitiesUIManager) this.resortFacilitiesUIManagerProvider.get(), (ResortAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
