package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.CheckInCheckOutAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCheckInCheckOutTimesAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final j<CheckInCheckOutAdapter> checkInCheckOutAdapterProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideCheckInCheckOutTimesAdaptersFactory(ResortDetailModule resortDetailModule, j<CheckInCheckOutAdapter> jVar) {
        this.module = resortDetailModule;
        this.checkInCheckOutAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideCheckInCheckOutTimesAdaptersFactory create(ResortDetailModule resortDetailModule, j<CheckInCheckOutAdapter> jVar) {
        return new ResortDetailModule_ProvideCheckInCheckOutTimesAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideCheckInCheckOutTimesAdapters(ResortDetailModule resortDetailModule, CheckInCheckOutAdapter checkInCheckOutAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideCheckInCheckOutTimesAdapters(checkInCheckOutAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m279get() {
        return provideCheckInCheckOutTimesAdapters(this.module, (CheckInCheckOutAdapter) this.checkInCheckOutAdapterProvider.get());
    }
}
