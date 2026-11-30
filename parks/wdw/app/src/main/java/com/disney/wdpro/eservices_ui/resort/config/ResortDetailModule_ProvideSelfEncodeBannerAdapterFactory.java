package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSelfEncodeBannerAdapterFactory implements e<com.disney.wdpro.commons.adapter.c> {
    private final ResortDetailModule module;
    private final j<ResortSelfEncodeBannerAdapter> selfEncodeBannerAdapterProvider;

    private ResortDetailModule_ProvideSelfEncodeBannerAdapterFactory(ResortDetailModule resortDetailModule, j<ResortSelfEncodeBannerAdapter> jVar) {
        this.module = resortDetailModule;
        this.selfEncodeBannerAdapterProvider = jVar;
    }

    public static ResortDetailModule_ProvideSelfEncodeBannerAdapterFactory create(ResortDetailModule resortDetailModule, j<ResortSelfEncodeBannerAdapter> jVar) {
        return new ResortDetailModule_ProvideSelfEncodeBannerAdapterFactory(resortDetailModule, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c provideSelfEncodeBannerAdapter(ResortDetailModule resortDetailModule, ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter) {
        return (com.disney.wdpro.commons.adapter.c) i.e(resortDetailModule.provideSelfEncodeBannerAdapter(resortSelfEncodeBannerAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c m311get() {
        return provideSelfEncodeBannerAdapter(this.module, (ResortSelfEncodeBannerAdapter) this.selfEncodeBannerAdapterProvider.get());
    }
}
