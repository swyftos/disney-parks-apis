package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeListener;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDynamicDataNotifiersModule_ProvideDynamicDataThemeCacheNotifier$mmdp_data_releaseFactory implements e<MmdpDynamicDataChangeListener<MmdpCMSDocument>> {
    private final MmdpDynamicDataNotifiersModule module;
    private final j<MmdpThemesCache> themeCacheProvider;

    private MmdpDynamicDataNotifiersModule_ProvideDynamicDataThemeCacheNotifier$mmdp_data_releaseFactory(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule, j<MmdpThemesCache> jVar) {
        this.module = mmdpDynamicDataNotifiersModule;
        this.themeCacheProvider = jVar;
    }

    public static MmdpDynamicDataNotifiersModule_ProvideDynamicDataThemeCacheNotifier$mmdp_data_releaseFactory create(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule, j<MmdpThemesCache> jVar) {
        return new MmdpDynamicDataNotifiersModule_ProvideDynamicDataThemeCacheNotifier$mmdp_data_releaseFactory(mmdpDynamicDataNotifiersModule, jVar);
    }

    public static MmdpDynamicDataChangeListener<MmdpCMSDocument> provideDynamicDataThemeCacheNotifier$mmdp_data_release(MmdpDynamicDataNotifiersModule mmdpDynamicDataNotifiersModule, MmdpThemesCache mmdpThemesCache) {
        return (MmdpDynamicDataChangeListener) i.e(mmdpDynamicDataNotifiersModule.provideDynamicDataThemeCacheNotifier$mmdp_data_release(mmdpThemesCache));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDynamicDataChangeListener<MmdpCMSDocument> m81get() {
        return provideDynamicDataThemeCacheNotifier$mmdp_data_release(this.module, (MmdpThemesCache) this.themeCacheProvider.get());
    }
}
