package com.disney.wdpro.opp.dine.menu_list.services;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MenuApiClientImpl_Factory implements e<MenuApiClientImpl> {
    private final j<x> clientProvider;
    private final j<FacilityEnvironment> environmentProvider;

    private MenuApiClientImpl_Factory(j<x> jVar, j<FacilityEnvironment> jVar2) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static MenuApiClientImpl_Factory create(j<x> jVar, j<FacilityEnvironment> jVar2) {
        return new MenuApiClientImpl_Factory(jVar, jVar2);
    }

    public static MenuApiClientImpl newInstance(x xVar, FacilityEnvironment facilityEnvironment) {
        return new MenuApiClientImpl(xVar, facilityEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuApiClientImpl m1290get() {
        return newInstance((x) this.clientProvider.get(), (FacilityEnvironment) this.environmentProvider.get());
    }
}
