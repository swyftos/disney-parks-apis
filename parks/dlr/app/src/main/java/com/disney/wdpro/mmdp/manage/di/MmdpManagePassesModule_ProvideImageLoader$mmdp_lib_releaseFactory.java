package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideImageLoader$mmdp_lib_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideImageLoader$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<MADefaultImageLoader> jVar) {
        this.module = mmdpManagePassesModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideImageLoader$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<MADefaultImageLoader> jVar) {
        return new MmdpManagePassesModule_ProvideImageLoader$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static MAImageLoader provideImageLoader$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mmdpManagePassesModule.provideImageLoader$mmdp_lib_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m238get() {
        return provideImageLoader$mmdp_lib_release(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
