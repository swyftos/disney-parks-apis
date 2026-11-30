package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideReservationRoomNumberAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<ResortRoomNumberAdapter> roomNumberAdapterProvider;

    private ResortDetailModule_ProvideReservationRoomNumberAdaptersFactory(ResortDetailModule resortDetailModule, j<ResortRoomNumberAdapter> jVar) {
        this.module = resortDetailModule;
        this.roomNumberAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideReservationRoomNumberAdaptersFactory create(ResortDetailModule resortDetailModule, j<ResortRoomNumberAdapter> jVar) {
        return new ResortDetailModule_ProvideReservationRoomNumberAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideReservationRoomNumberAdapters(ResortDetailModule resortDetailModule, ResortRoomNumberAdapter resortRoomNumberAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideReservationRoomNumberAdapters(resortRoomNumberAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m300get() {
        return provideReservationRoomNumberAdapters(this.module, (ResortRoomNumberAdapter) this.roomNumberAdapterProvider.get());
    }
}
