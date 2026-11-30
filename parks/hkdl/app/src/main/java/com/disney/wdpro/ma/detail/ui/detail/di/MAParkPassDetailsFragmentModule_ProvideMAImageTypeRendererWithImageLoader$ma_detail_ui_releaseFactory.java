package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAParkPassDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = mAParkPassDetailsFragmentModule;
        this.defaultLoaderProvider = jVar;
    }

    public static MAParkPassDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        return new MAParkPassDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory(mAParkPassDetailsFragmentModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mAParkPassDetailsFragmentModule.provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m102get() {
        return provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
