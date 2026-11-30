package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifierV2$orion_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<OrionCMSGeniePlusV2Document>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document>>> listenersProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifierV2$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document>>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifierV2$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document>>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifierV2$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<OrionCMSGeniePlusV2Document> provideConfigDynamicDataChangeNotifierV2$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(orionDynamicDataConfigurationModule.provideConfigDynamicDataChangeNotifierV2$orion_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<OrionCMSGeniePlusV2Document> m44get() {
        return provideConfigDynamicDataChangeNotifierV2$orion_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
