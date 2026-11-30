package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalCommonDocument>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument>>> listenersProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument>>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument>>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalCommonDocument> provideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(orionDynamicDataConfigurationModule.provideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalCommonDocument> m48get() {
        return provideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
