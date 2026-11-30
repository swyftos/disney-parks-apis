package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideMAImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideMAImageLoaderFactory(MACancelPartyModule mACancelPartyModule, j<MADefaultImageLoader> jVar) {
        this.module = mACancelPartyModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static MACancelPartyModule_ProvideMAImageLoaderFactory create(MACancelPartyModule mACancelPartyModule, j<MADefaultImageLoader> jVar) {
        return new MACancelPartyModule_ProvideMAImageLoaderFactory(mACancelPartyModule, jVar);
    }

    public static MAImageLoader provideMAImageLoader(MACancelPartyModule mACancelPartyModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mACancelPartyModule.provideMAImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m44get() {
        return provideMAImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
