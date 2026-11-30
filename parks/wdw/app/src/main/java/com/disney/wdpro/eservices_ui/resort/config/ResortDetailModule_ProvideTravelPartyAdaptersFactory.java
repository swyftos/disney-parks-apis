package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.TravelPartyAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideTravelPartyAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<TravelPartyAdapter> travelPartyAdapterProvider;

    private ResortDetailModule_ProvideTravelPartyAdaptersFactory(ResortDetailModule resortDetailModule, j<TravelPartyAdapter> jVar) {
        this.module = resortDetailModule;
        this.travelPartyAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideTravelPartyAdaptersFactory create(ResortDetailModule resortDetailModule, j<TravelPartyAdapter> jVar) {
        return new ResortDetailModule_ProvideTravelPartyAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideTravelPartyAdapters(ResortDetailModule resortDetailModule, TravelPartyAdapter travelPartyAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideTravelPartyAdapters(travelPartyAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m317get() {
        return provideTravelPartyAdapters(this.module, (TravelPartyAdapter) this.travelPartyAdapterProvider.get());
    }
}
