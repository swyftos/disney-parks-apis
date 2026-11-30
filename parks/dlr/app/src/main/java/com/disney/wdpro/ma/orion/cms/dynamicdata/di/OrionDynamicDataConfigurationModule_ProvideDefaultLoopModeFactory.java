package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory implements e<MAAssetType.MAVideoLoopMode> {
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        this.module = orionDynamicDataConfigurationModule;
    }

    public static OrionDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        return new OrionDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory(orionDynamicDataConfigurationModule);
    }

    public static MAAssetType.MAVideoLoopMode provideDefaultLoopMode(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule) {
        return (MAAssetType.MAVideoLoopMode) i.e(orionDynamicDataConfigurationModule.provideDefaultLoopMode());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetType.MAVideoLoopMode m55get() {
        return provideDefaultLoopMode(this.module);
    }
}
