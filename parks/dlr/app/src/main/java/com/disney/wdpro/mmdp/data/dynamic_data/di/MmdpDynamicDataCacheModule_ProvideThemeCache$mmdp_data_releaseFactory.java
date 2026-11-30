package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfiguration;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import com.disney.wdpro.mmdp.data.utils.AssetUrlHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDynamicDataCacheModule_ProvideThemeCache$mmdp_data_releaseFactory implements e<MmdpThemesCache> {
    private final j<AssetUrlHelper> assetUrlHelperProvider;
    private final j<o> crashHelperProvider;
    private final MmdpDynamicDataCacheModule module;
    private final j<MmdpThemeVisibilityConfiguration> visibilityConfigurationProvider;

    private MmdpDynamicDataCacheModule_ProvideThemeCache$mmdp_data_releaseFactory(MmdpDynamicDataCacheModule mmdpDynamicDataCacheModule, j<AssetUrlHelper> jVar, j<MmdpThemeVisibilityConfiguration> jVar2, j<o> jVar3) {
        this.module = mmdpDynamicDataCacheModule;
        this.assetUrlHelperProvider = jVar;
        this.visibilityConfigurationProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static MmdpDynamicDataCacheModule_ProvideThemeCache$mmdp_data_releaseFactory create(MmdpDynamicDataCacheModule mmdpDynamicDataCacheModule, j<AssetUrlHelper> jVar, j<MmdpThemeVisibilityConfiguration> jVar2, j<o> jVar3) {
        return new MmdpDynamicDataCacheModule_ProvideThemeCache$mmdp_data_releaseFactory(mmdpDynamicDataCacheModule, jVar, jVar2, jVar3);
    }

    public static MmdpThemesCache provideThemeCache$mmdp_data_release(MmdpDynamicDataCacheModule mmdpDynamicDataCacheModule, AssetUrlHelper assetUrlHelper, MmdpThemeVisibilityConfiguration mmdpThemeVisibilityConfiguration, o oVar) {
        return (MmdpThemesCache) i.e(mmdpDynamicDataCacheModule.provideThemeCache$mmdp_data_release(assetUrlHelper, mmdpThemeVisibilityConfiguration, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpThemesCache m74get() {
        return provideThemeCache$mmdp_data_release(this.module, (AssetUrlHelper) this.assetUrlHelperProvider.get(), (MmdpThemeVisibilityConfiguration) this.visibilityConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
