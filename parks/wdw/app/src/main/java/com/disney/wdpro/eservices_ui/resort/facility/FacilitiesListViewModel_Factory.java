package com.disney.wdpro.eservices_ui.resort.facility;

import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class FacilitiesListViewModel_Factory implements e<FacilitiesListViewModel> {
    private final j<ResortAnalyticsUtils> analyticsUtilsProvider;
    private final j<ResortFacilitiesUIManager> resortFacilitiesUIManagerProvider;

    private FacilitiesListViewModel_Factory(j<ResortFacilitiesUIManager> jVar, j<ResortAnalyticsUtils> jVar2) {
        this.resortFacilitiesUIManagerProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
    }

    public static FacilitiesListViewModel_Factory create(j<ResortFacilitiesUIManager> jVar, j<ResortAnalyticsUtils> jVar2) {
        return new FacilitiesListViewModel_Factory(jVar, jVar2);
    }

    public static FacilitiesListViewModel newInstance(ResortFacilitiesUIManager resortFacilitiesUIManager, ResortAnalyticsUtils resortAnalyticsUtils) {
        return new FacilitiesListViewModel(resortFacilitiesUIManager, resortAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilitiesListViewModel m333get() {
        return newInstance((ResortFacilitiesUIManager) this.resortFacilitiesUIManagerProvider.get(), (ResortAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
