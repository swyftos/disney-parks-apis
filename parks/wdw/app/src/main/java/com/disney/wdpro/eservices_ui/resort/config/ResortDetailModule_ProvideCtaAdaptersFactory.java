package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortCTADelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCtaAdaptersFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<ResortCTADelegateAdapter> resortCTADelegateAdapterProvider;

    private ResortDetailModule_ProvideCtaAdaptersFactory(ResortDetailModule resortDetailModule, j<ResortCTADelegateAdapter> jVar) {
        this.module = resortDetailModule;
        this.resortCTADelegateAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideCtaAdaptersFactory create(ResortDetailModule resortDetailModule, j<ResortCTADelegateAdapter> jVar) {
        return new ResortDetailModule_ProvideCtaAdaptersFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideCtaAdapters(ResortDetailModule resortDetailModule, ResortCTADelegateAdapter resortCTADelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideCtaAdapters(resortCTADelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m285get() {
        return provideCtaAdapters(this.module, (ResortCTADelegateAdapter) this.resortCTADelegateAdapterProvider.get());
    }
}
