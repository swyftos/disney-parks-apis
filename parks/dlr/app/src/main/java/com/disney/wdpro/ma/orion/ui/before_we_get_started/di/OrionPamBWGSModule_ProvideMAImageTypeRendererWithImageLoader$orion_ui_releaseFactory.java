package com.disney.wdpro.ma.orion.ui.before_we_get_started.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamBWGSModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final OrionPamBWGSModule module;

    private OrionPamBWGSModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory(OrionPamBWGSModule orionPamBWGSModule, j<MADefaultImageLoader> jVar) {
        this.module = orionPamBWGSModule;
        this.defaultLoaderProvider = jVar;
    }

    public static OrionPamBWGSModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory create(OrionPamBWGSModule orionPamBWGSModule, j<MADefaultImageLoader> jVar) {
        return new OrionPamBWGSModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory(orionPamBWGSModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$orion_ui_release(OrionPamBWGSModule orionPamBWGSModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionPamBWGSModule.provideMAImageTypeRendererWithImageLoader$orion_ui_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m3get() {
        return provideMAImageTypeRendererWithImageLoader$orion_ui_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
