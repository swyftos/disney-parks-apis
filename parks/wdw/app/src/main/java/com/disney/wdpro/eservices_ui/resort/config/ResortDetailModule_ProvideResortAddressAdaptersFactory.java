package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortAddressAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortAddressAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<ResortAddressAdapter> resortAddressAdapterProvider;

    private ResortDetailModule_ProvideResortAddressAdaptersFactory(ResortDetailModule resortDetailModule, j<ResortAddressAdapter> jVar) {
        this.module = resortDetailModule;
        this.resortAddressAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideResortAddressAdaptersFactory create(ResortDetailModule resortDetailModule, j<ResortAddressAdapter> jVar) {
        return new ResortDetailModule_ProvideResortAddressAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideResortAddressAdapters(ResortDetailModule resortDetailModule, ResortAddressAdapter resortAddressAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideResortAddressAdapters(resortAddressAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m301get() {
        return provideResortAddressAdapters(this.module, (ResortAddressAdapter) this.resortAddressAdapterProvider.get());
    }
}
