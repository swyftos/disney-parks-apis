package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MACancelPartyModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory(MACancelPartyModule mACancelPartyModule, j<MADefaultImageLoader> jVar) {
        this.module = mACancelPartyModule;
        this.defaultLoaderProvider = jVar;
    }

    public static MACancelPartyModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory create(MACancelPartyModule mACancelPartyModule, j<MADefaultImageLoader> jVar) {
        return new MACancelPartyModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory(mACancelPartyModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(MACancelPartyModule mACancelPartyModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mACancelPartyModule.provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m45get() {
        return provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
