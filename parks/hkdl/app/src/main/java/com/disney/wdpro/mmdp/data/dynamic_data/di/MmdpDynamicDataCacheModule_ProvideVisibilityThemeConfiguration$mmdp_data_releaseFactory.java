package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfiguration;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfigurationImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDynamicDataCacheModule_ProvideVisibilityThemeConfiguration$mmdp_data_releaseFactory implements e<MmdpThemeVisibilityConfiguration> {
    private final j<MmdpThemeVisibilityConfigurationImpl> implProvider;
    private final MmdpDynamicDataCacheModule module;

    private MmdpDynamicDataCacheModule_ProvideVisibilityThemeConfiguration$mmdp_data_releaseFactory(MmdpDynamicDataCacheModule mmdpDynamicDataCacheModule, j<MmdpThemeVisibilityConfigurationImpl> jVar) {
        this.module = mmdpDynamicDataCacheModule;
        this.implProvider = jVar;
    }

    public static MmdpDynamicDataCacheModule_ProvideVisibilityThemeConfiguration$mmdp_data_releaseFactory create(MmdpDynamicDataCacheModule mmdpDynamicDataCacheModule, j<MmdpThemeVisibilityConfigurationImpl> jVar) {
        return new MmdpDynamicDataCacheModule_ProvideVisibilityThemeConfiguration$mmdp_data_releaseFactory(mmdpDynamicDataCacheModule, jVar);
    }

    public static MmdpThemeVisibilityConfiguration provideVisibilityThemeConfiguration$mmdp_data_release(MmdpDynamicDataCacheModule mmdpDynamicDataCacheModule, MmdpThemeVisibilityConfigurationImpl mmdpThemeVisibilityConfigurationImpl) {
        return (MmdpThemeVisibilityConfiguration) i.e(mmdpDynamicDataCacheModule.provideVisibilityThemeConfiguration$mmdp_data_release(mmdpThemeVisibilityConfigurationImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpThemeVisibilityConfiguration m75get() {
        return provideVisibilityThemeConfiguration$mmdp_data_release(this.module, (MmdpThemeVisibilityConfigurationImpl) this.implProvider.get());
    }
}
