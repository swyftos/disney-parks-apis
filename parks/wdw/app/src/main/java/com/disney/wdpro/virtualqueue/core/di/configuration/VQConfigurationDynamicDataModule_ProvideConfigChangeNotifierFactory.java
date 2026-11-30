package com.disney.wdpro.virtualqueue.core.di.configuration;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQRawCmsConfiguration;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes30.dex */
public final class VQConfigurationDynamicDataModule_ProvideConfigChangeNotifierFactory implements e<MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration>> {
    private final VQConfigurationDynamicDataModule module;

    private VQConfigurationDynamicDataModule_ProvideConfigChangeNotifierFactory(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule) {
        this.module = vQConfigurationDynamicDataModule;
    }

    public static VQConfigurationDynamicDataModule_ProvideConfigChangeNotifierFactory create(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule) {
        return new VQConfigurationDynamicDataModule_ProvideConfigChangeNotifierFactory(vQConfigurationDynamicDataModule);
    }

    public static MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration> provideConfigChangeNotifier(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(vQConfigurationDynamicDataModule.provideConfigChangeNotifier());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration> m18get() {
        return provideConfigChangeNotifier(this.module);
    }
}
