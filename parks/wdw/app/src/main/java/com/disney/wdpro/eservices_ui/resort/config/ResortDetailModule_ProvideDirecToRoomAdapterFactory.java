package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideDirecToRoomAdapterFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final j<DirectToRoomAdapter> directToRoomAdapterProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideDirecToRoomAdapterFactory(ResortDetailModule resortDetailModule, j<DirectToRoomAdapter> jVar) {
        this.module = resortDetailModule;
        this.directToRoomAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideDirecToRoomAdapterFactory create(ResortDetailModule resortDetailModule, j<DirectToRoomAdapter> jVar) {
        return new ResortDetailModule_ProvideDirecToRoomAdapterFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideDirecToRoomAdapter(ResortDetailModule resortDetailModule, DirectToRoomAdapter directToRoomAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideDirecToRoomAdapter(directToRoomAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m289get() {
        return provideDirecToRoomAdapter(this.module, (DirectToRoomAdapter) this.directToRoomAdapterProvider.get());
    }
}
