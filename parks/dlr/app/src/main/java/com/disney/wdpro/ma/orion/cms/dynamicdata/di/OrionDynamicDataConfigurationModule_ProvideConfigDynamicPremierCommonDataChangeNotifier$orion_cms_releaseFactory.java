package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<OrionCMSPremierCommonDocument>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierCommonDocument>>> listenersProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierCommonDocument>>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierCommonDocument>>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<OrionCMSPremierCommonDocument> provideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierCommonDocument>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(orionDynamicDataConfigurationModule.provideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<OrionCMSPremierCommonDocument> m52get() {
        return provideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
