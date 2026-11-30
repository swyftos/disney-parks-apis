package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import gp.l;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailsAdapter_MembersInjector implements im0.b<ResortDetailsAdapter> {
    private final jm0.j<DirectToRoomAdapter> directToRoomAdapterProvider;
    private final jm0.j<l> facilityDetailScreenConfigsWrapperProvider;

    private ResortDetailsAdapter_MembersInjector(jm0.j<l> jVar, jm0.j<DirectToRoomAdapter> jVar2) {
        this.facilityDetailScreenConfigsWrapperProvider = jVar;
        this.directToRoomAdapterProvider = jVar2;
    }

    public static im0.b<ResortDetailsAdapter> create(jm0.j<l> jVar, jm0.j<DirectToRoomAdapter> jVar2) {
        return new ResortDetailsAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectDirectToRoomAdapter(ResortDetailsAdapter resortDetailsAdapter, DirectToRoomAdapter directToRoomAdapter) {
        resortDetailsAdapter.directToRoomAdapter = directToRoomAdapter;
    }

    public static void injectFacilityDetailScreenConfigsWrapper(ResortDetailsAdapter resortDetailsAdapter, l lVar) {
        resortDetailsAdapter.facilityDetailScreenConfigsWrapper = lVar;
    }

    public void injectMembers(ResortDetailsAdapter resortDetailsAdapter) {
        injectFacilityDetailScreenConfigsWrapper(resortDetailsAdapter, (l) this.facilityDetailScreenConfigsWrapperProvider.get());
        injectDirectToRoomAdapter(resortDetailsAdapter, (DirectToRoomAdapter) this.directToRoomAdapterProvider.get());
    }
}
