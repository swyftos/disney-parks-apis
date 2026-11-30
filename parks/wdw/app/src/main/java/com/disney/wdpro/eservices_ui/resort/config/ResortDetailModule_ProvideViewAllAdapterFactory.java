package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.ui.adapters.ViewMyPlansAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideViewAllAdapterFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<ViewMyPlansAdapter> viewMyPlansAdapterProvider;

    private ResortDetailModule_ProvideViewAllAdapterFactory(ResortDetailModule resortDetailModule, j<ViewMyPlansAdapter> jVar) {
        this.module = resortDetailModule;
        this.viewMyPlansAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideViewAllAdapterFactory create(ResortDetailModule resortDetailModule, j<ViewMyPlansAdapter> jVar) {
        return new ResortDetailModule_ProvideViewAllAdapterFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideViewAllAdapter(ResortDetailModule resortDetailModule, ViewMyPlansAdapter viewMyPlansAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideViewAllAdapter(viewMyPlansAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m318get() {
        return provideViewAllAdapter(this.module, (ViewMyPlansAdapter) this.viewMyPlansAdapterProvider.get());
    }
}
