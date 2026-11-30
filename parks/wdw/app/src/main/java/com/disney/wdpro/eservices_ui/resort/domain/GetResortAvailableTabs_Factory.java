package com.disney.wdpro.eservices_ui.resort.domain;

import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class GetResortAvailableTabs_Factory implements e<GetResortAvailableTabs> {
    private final j<ResortFacilitiesUIManager> resortFacilitiesUIManagerProvider;

    private GetResortAvailableTabs_Factory(j<ResortFacilitiesUIManager> jVar) {
        this.resortFacilitiesUIManagerProvider = jVar;
    }

    public static GetResortAvailableTabs_Factory create(j<ResortFacilitiesUIManager> jVar) {
        return new GetResortAvailableTabs_Factory(jVar);
    }

    public static GetResortAvailableTabs newInstance(ResortFacilitiesUIManager resortFacilitiesUIManager) {
        return new GetResortAvailableTabs(resortFacilitiesUIManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetResortAvailableTabs m330get() {
        return newInstance((ResortFacilitiesUIManager) this.resortFacilitiesUIManagerProvider.get());
    }
}
