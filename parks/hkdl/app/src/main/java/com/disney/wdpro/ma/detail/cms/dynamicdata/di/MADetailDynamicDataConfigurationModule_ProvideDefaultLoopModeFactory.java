package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory implements e<MAAssetType.MAVideoLoopMode> {
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule) {
        this.module = mADetailDynamicDataConfigurationModule;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule) {
        return new MADetailDynamicDataConfigurationModule_ProvideDefaultLoopModeFactory(mADetailDynamicDataConfigurationModule);
    }

    public static MAAssetType.MAVideoLoopMode provideDefaultLoopMode(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule) {
        return (MAAssetType.MAVideoLoopMode) i.e(mADetailDynamicDataConfigurationModule.provideDefaultLoopMode());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetType.MAVideoLoopMode m4get() {
        return provideDefaultLoopMode(this.module);
    }
}
