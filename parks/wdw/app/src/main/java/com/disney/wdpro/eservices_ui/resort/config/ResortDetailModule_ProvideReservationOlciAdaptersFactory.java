package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortOlciAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideReservationOlciAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final j<ResortOlciAdapter> facilityOlciDelegateAdapterProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvideReservationOlciAdaptersFactory(ResortDetailModule resortDetailModule, j<ResortOlciAdapter> jVar) {
        this.module = resortDetailModule;
        this.facilityOlciDelegateAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideReservationOlciAdaptersFactory create(ResortDetailModule resortDetailModule, j<ResortOlciAdapter> jVar) {
        return new ResortDetailModule_ProvideReservationOlciAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideReservationOlciAdapters(ResortDetailModule resortDetailModule, ResortOlciAdapter resortOlciAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideReservationOlciAdapters(resortOlciAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m299get() {
        return provideReservationOlciAdapters(this.module, (ResortOlciAdapter) this.facilityOlciDelegateAdapterProvider.get());
    }
}
