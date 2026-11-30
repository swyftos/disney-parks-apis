package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.RoomInfoAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideRoomInfoAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<RoomInfoAdapter> roomInfoAdapterProvider;

    private ResortDetailModule_ProvideRoomInfoAdaptersFactory(ResortDetailModule resortDetailModule, j<RoomInfoAdapter> jVar) {
        this.module = resortDetailModule;
        this.roomInfoAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideRoomInfoAdaptersFactory create(ResortDetailModule resortDetailModule, j<RoomInfoAdapter> jVar) {
        return new ResortDetailModule_ProvideRoomInfoAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideRoomInfoAdapters(ResortDetailModule resortDetailModule, RoomInfoAdapter roomInfoAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideRoomInfoAdapters(roomInfoAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m309get() {
        return provideRoomInfoAdapters(this.module, (RoomInfoAdapter) this.roomInfoAdapterProvider.get());
    }
}
