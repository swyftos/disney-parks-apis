package com.disney.wdpro.opp.dine.menu_list.services;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuApiClientImpl_Factory implements e<MenuApiClientImpl> {
    private final j<y> clientProvider;
    private final j<FacilityEnvironment> environmentProvider;

    private MenuApiClientImpl_Factory(j<y> jVar, j<FacilityEnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static MenuApiClientImpl_Factory create(j<y> jVar, j<FacilityEnvironment> jVar2) {
        return new MenuApiClientImpl_Factory(jVar, jVar2);
    }

    public static MenuApiClientImpl newInstance(y yVar, FacilityEnvironment facilityEnvironment) {
        return new MenuApiClientImpl(yVar, facilityEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuApiClientImpl m1290get() {
        return newInstance((y) this.clientProvider.get(), (FacilityEnvironment) this.environmentProvider.get());
    }
}
