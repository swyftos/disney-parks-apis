package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2Document;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideConfigDynamicBannerDataChangeNotifierV2$orion_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<OrionCMSBannerGeniePlusV2Document>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<OrionCMSBannerGeniePlusV2Document>>> listenersProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideConfigDynamicBannerDataChangeNotifierV2$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSBannerGeniePlusV2Document>>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideConfigDynamicBannerDataChangeNotifierV2$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSBannerGeniePlusV2Document>>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideConfigDynamicBannerDataChangeNotifierV2$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<OrionCMSBannerGeniePlusV2Document> provideConfigDynamicBannerDataChangeNotifierV2$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<OrionCMSBannerGeniePlusV2Document>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(orionDynamicDataConfigurationModule.provideConfigDynamicBannerDataChangeNotifierV2$orion_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<OrionCMSBannerGeniePlusV2Document> m40get() {
        return provideConfigDynamicBannerDataChangeNotifierV2$orion_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
